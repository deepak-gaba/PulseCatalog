# Architecture decisions

Short records of the choices that shape this codebase, why they were made, and what they cost.

## 1. A single module with package boundaries

**Decision:** one `:app` module, split into the packages `core / data / domain / feature / di / navigation`.
**Why:** the brief asked for a single module, and three screens don't justify the build overhead of multiple modules. The packages follow the same seams a multi-module split would (`feature` depends on `domain`, `data` implements `domain`), so each package can later become its own module without moving code between layers.
**Cost:** the compiler doesn't enforce the boundaries; they hold by convention and code review.

## 2. MVI: `StateFlow` for state, `Channel` for effects

**Decision:** `MviViewModel<S, I, E>` exposes one immutable `state: StateFlow<S>`, one `onIntent(I)` entry point, and `effects: Flow<E>` backed by a buffered `Channel`.
**Why:** a single state object makes every screen a pure function of that state, which keeps it easy to preview and test. One-time events (navigation, snackbars) must not replay after rotation the way state does, so they go through a `Channel`. The UI collects effects only while the screen is STARTED (`ObserveAsEffects`), using `Dispatchers.Main.immediate` so an effect isn't lost between frames.
**Cost:** some boilerplate per screen (a Contract file with State, Intent and Effect).

## 3. Room is the single source of truth

**Decision:** repositories expose Room `Flow`s. Network calls only write into Room. Bookmarks live in their own table.
**Why:** offline support comes for free, the UI updates on its own after a sync, and search works offline through a local `LIKE` query. Because bookmarks are in a separate table, refreshing products can never erase them.
Simulated restocks live in a local-only `restockedUnits` column. `upsertFromRemote` carries it over whenever server data is written, so the next sync can't undo a restock. Domain stock = server stock + local units.
**Cost:** the local search is broader than the server's: it also matches brand and category, so offline results can differ slightly. Search results are added to the cache, so it grows; it's capped in practice by DummyJSON's 194 products.

## 4. One debounced query drives both cache and network

**Decision:** the text field updates `state.query` on every keystroke. A query debounced by 350 ms, trimmed and de-duplicated, then feeds both the Room query (`flatMapLatest`) and the network refresh. A new refresh cancels the one still in flight.
**Why:** typing stays responsive, the network sees one request per settled query, and the list and the server request always use the same query.

## 5. Retry and failure simulation as OkHttp interceptors

**Decision:**
- `RetryInterceptor` retries only safe-to-repeat methods (GET, HEAD, OPTIONS, PUT, DELETE), on `IOException`, 408, 429 and 5xx, with exponential backoff.
- `FailureSimulationInterceptor` is registered after it.
- The retry callback and the sleep function are injected.

**Why:** this covers every caller, including Retrofit, the Java health check and anything added later, without touching call sites. Registering the simulator after the retry interceptor means the Diagnostics switch exercises the real retry path rather than a fake one. Injecting the sleep function lets tests check the backoff schedule without actually waiting.
**Cost:** the retry blocks an OkHttp dispatcher thread while it waits. That's fine at this request volume, but a coroutine-level retry would be better for long backoffs.

## 6. Analytics behind an interface, with multibinding

**Decision:** features call `AnalyticsTracker`. Hilt binds that to `CompositeAnalyticsTracker`, which fans out to a `Set<AnalyticsTracker>` (`@IntoSet`). Vendor SDKs are wrapped in adapters (`VendorAnalyticsAdapter`).
**Why:** feature code never imports a vendor SDK. Adding or removing a backend is one binding, and the Diagnostics event log is just another tracker in the set.

## 7. Java/RxJava legacy code kept as is, bridged at the repository

**Decision:** `RxHealthService` stays in Java and RxJava. It gets its `Scheduler` injected and uses `onErrorReturn` to turn transport failures into an unhealthy report. Kotlin calls it with `Single.await()` in `DefaultDiagnosticsRepository`.
**Why:** this mirrors a real migration: legacy code is wrapped, not rewritten. The `@NonNull`/`@Nullable` annotations give Kotlin correct nullable types (`detail: String?`). Injecting the scheduler makes the class testable with `Schedulers.trampoline()`. Coroutine cancellation disposes the Rx subscription.

## 8. Type-safe navigation, arguments read from `SavedStateHandle`

**Decision:** each route is a `@Serializable` type that sits in its feature's `*Navigation.kt` file, next to that feature's `NavGraphBuilder`/`NavController` extension functions. `ProductDetailViewModel` reads its id with `savedStateHandle.toRoute<ProductDetailRoute>()`.
**Why:** argument errors are caught at compile time, the id survives the app process being killed, and each feature owns its own navigation API.

## 9. Toolchain choices

- **Versions:** AGP 8.9.1, Kotlin 2.1.10 and Gradle 8.12.1. These are stable, support JDK 17, and fit compileSdk 35.
- **Detekt Kotlin pin:** Detekt 1.23.8 embeds a Kotlin 2.0 compiler, so the root build forces `org.jetbrains.kotlin:*` to 2.0.21 on the `detekt` configuration only. Without this, Detekt refuses to run alongside Kotlin 2.1.
- **ktlint override in Gradle:** Spotless ignored `ktlint_class_signature_rule_force_multiline_when_parameter_count_greater_or_equal_than` when it was in `.editorconfig`, so it is passed through `editorConfigOverride` instead.
- **MockK 1.14.5:** on 1.13.x, a suspend function stubbed to return `Result.failure(...)` came back as a success (an inline value class boxing bug). 1.14.5 handles it correctly.
- **Detekt rule exclusion:** `MatchingDeclarationName` is turned off for `*Navigation.kt` files, because those files deliberately pair a route type with its extension functions.

## 10. Catalog list resets to the top when the filter changes

**Decision:** the state records which filter (`resultsFilter`) the current products belong to. When it changes, the screen calls `LazyListState.requestScrollToItem(0)` from a `SideEffect`, which takes effect on the next layout pass.
**Why:** a lazy list keeps its first visible item in place by key. Without this, clearing a category filter would open the full list at that category's position. Remembering the last-seen filter with `rememberSaveable` keeps the scroll position when you come back from the detail screen.

## 11. Known limitations and next steps

- **No pagination:** the catalog fetches the first 100 products. Room + Paging 3 with a `RemoteMediator` is the natural next step.
- **Database schema:** it's at version 1 (the app hasn't shipped, so `restockedUnits` was added without a migration), and the schema is exported to `app/schemas` for future migration tests. No migrations exist yet.
- **No instrumented tests:** there are no Compose UI tests or DAO tests on a device yet.
- **Release build not run on a device:** it has R8 and resource shrinking enabled, and `assembleRelease` builds cleanly. But the minified APK hasn't been installed and run, and CI only builds debug.
