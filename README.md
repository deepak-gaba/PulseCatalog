# PulseCatalog

An offline-first product catalog for Android, built on [DummyJSON](https://dummyjson.com/) with Jetpack Compose (Material 3), Clean Architecture and MVI.

| Screen | What it shows |
| --- | --- |
| **Catalog** | Debounced search, category filter chips, pull-to-refresh, shimmer placeholders, error and offline states. Room is the single source of truth. |
| **Detail** | Product from `GET /products/{id}`, falling back to the cached copy. Bookmark toggle saved in Room. A simulated restock shows its result in a one-time Snackbar. The product id is read from `SavedStateHandle`. |
| **Diagnostics** | Live Room cache count, an in-memory analytics event log, a switch that simulates network failure, and a legacy Java/RxJava health check bridged to coroutines. |

## Requirements

- JDK 17
- Android SDK with platform 35 (set `sdk.dir` in `local.properties` or `ANDROID_HOME`)
- The Gradle wrapper is included (Gradle 8.12.1)

## Commands

```bash
./gradlew assembleDebug testDebugUnitTest   # build + unit tests
./gradlew spotlessCheck detekt              # ktlint formatting + static analysis
./gradlew spotlessApply                     # auto-format
```

Detekt reports go to `build/reports/detekt/`. Test reports go to `app/build/reports/tests/testDebugUnitTest/`.

## Stack

Kotlin 2.1 · Compose BOM 2025.02 · Material 3 · Navigation Compose (type-safe routes) · Hilt · Retrofit + OkHttp + kotlinx.serialization · Room · Coil 3 · Coroutines/Flow · RxJava 3 + kotlinx-coroutines-rx3 · JUnit 4, MockK, Turbine, MockWebServer · Detekt, Spotless (ktlint). Every version lives in [`gradle/libs.versions.toml`](gradle/libs.versions.toml).

## Architecture

The app is a single module with strict package boundaries. Dependencies point inward: `feature → domain ← data`. `core` is shared infrastructure.

```
com.pulsecatalog
├── core/
│   ├── analytics/    AnalyticsTracker interface, composite tracker, in-memory log, mock vendor SDK adapter
│   ├── common/       suspendRunCatching (never swallows cancellation)
│   ├── legacy/       LegacyDiagnosticsHelper.java, RxHealthService.java (RxJava Single)
│   ├── mvi/          MviViewModel base: StateFlow state + Channel effects
│   ├── network/      RetryInterceptor, FailureSimulationInterceptor, NetworkMonitor, error mapping
│   └── ui/           theme, shimmer, error/empty/offline components, effect collector, formatters
├── data/
│   ├── remote/       ProductApi (Retrofit) + DTOs
│   ├── local/        PulseDatabase, DAOs, entities (schema exported to app/schemas)
│   ├── mapper/       DTO → entity → domain
│   └── repository/   OfflineFirstProductRepository, DefaultDiagnosticsRepository
├── domain/
│   ├── model/        Product, ProductDetail, HealthStatus, DiagnosticEvent, ...
│   ├── repository/   Repository interfaces
│   └── usecase/      One small use case per action
├── feature/
│   ├── catalog/      Contract (State/Intent/Effect), ViewModel, Screen, Navigation
│   ├── detail/
│   └── diagnostics/
├── di/               Hilt modules (network, database, bindings)
└── navigation/       PulseNavHost
```

### Data flow (Catalog)

```
QueryChanged ─▶ rawQuery ─debounce 350ms─▶ searchQuery ─┬─▶ Room LIKE query (flatMapLatest) ─▶ state.products
                                                        └─▶ refresh: GET /products[/search] ─▶ upsert into Room
```

The UI never reads from the network directly. A successful sync writes to Room, and the Room `Flow` pushes the update back to the UI. When the network fails, the cached results stay on screen and a banner explains why.

### Networking

OkHttp application interceptors run in this order: `RetryInterceptor` → `FailureSimulationInterceptor` → logging (debug builds only).

- **Retries:** safe-to-repeat requests (such as GET) are retried on `IOException`, 408, 429 and 5xx, with exponential backoff (300 ms, then 600 ms).
- **Simulated failure:** the simulator sits after the retry interceptor, so turning it on in Diagnostics exercises the real retry path. Each retry shows up as a `network_retry` event in the log.

### Analytics

Features depend only on `AnalyticsTracker`. Hilt collects every implementation into a set (`@IntoSet`) behind `CompositeAnalyticsTracker`. Today the set has the in-memory event log shown on Diagnostics and `VendorAnalyticsAdapter`, which maps events onto a mock third-party SDK's naming rules. Adding a backend takes one more binding.

### Kotlin ↔ Java interop

`RxHealthService.check()` returns a `Single<HealthReport>`, with `@NonNull`/`@Nullable` on its API so Kotlin sees `String` and `String?` correctly. `DefaultDiagnosticsRepository` calls it with `kotlinx.coroutines.rx3.await()`, so it runs as a suspend call and is disposed if the coroutine is cancelled.

## Tests

| Test | Covers |
| --- | --- |
| `CatalogViewModelTest` (MockK + Turbine) | Initial load, search debounce, category toggle, full-screen error vs. stale-data banner, offline banner, pull-to-refresh indicator, one-time navigation effect |
| `RetryInterceptorTest` (MockWebServer) | Backoff schedule, exhausting retries, no retry for 4xx or POST, `IOException` recovery, simulated failure |
| `RxHealthServiceTest` (MockWebServer) | Healthy, degraded and transport-failure reports; the coroutine `await()` bridge |
| `LegacyDiagnosticsHelperTest` | Latency grades, detail cleanup, summary format |

## CI

- **GitHub Actions** ([`.github/workflows/android-ci.yml`](.github/workflows/android-ci.yml)): Spotless and Detekt, then `assembleDebug testDebugUnitTest`. Reports and the debug APK are uploaded as artifacts.
- **Jenkins** ([`Jenkinsfile`](Jenkinsfile)): the same stages, plus JUnit publishing.

Design rationale and trade-offs are in [`docs/DECISIONS.md`](docs/DECISIONS.md).
