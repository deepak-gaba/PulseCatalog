package com.pulsecatalog.feature.catalog

import app.cash.turbine.test
import com.pulsecatalog.core.analytics.AnalyticsTracker
import com.pulsecatalog.core.network.NetworkMonitor
import com.pulsecatalog.domain.model.Product
import com.pulsecatalog.domain.usecase.ObserveCatalogUseCase
import com.pulsecatalog.domain.usecase.ObserveCategoriesUseCase
import com.pulsecatalog.domain.usecase.RefreshCatalogUseCase
import com.pulsecatalog.testing.MainDispatcherRule
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class CatalogViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val observeCatalog = mockk<ObserveCatalogUseCase>()
    private val observeCategories = mockk<ObserveCategoriesUseCase>()
    private val refreshCatalog = mockk<RefreshCatalogUseCase>()
    private val networkMonitor = mockk<NetworkMonitor>()
    private val analytics = mockk<AnalyticsTracker>(relaxed = true)

    private val cachedProducts = MutableStateFlow<List<Product>>(emptyList())
    private val online = MutableStateFlow(true)

    @Before
    fun setUp() {
        every { observeCatalog(any(), any()) } returns cachedProducts
        every { observeCategories() } returns flowOf(listOf("beauty", "laptops"))
        every { networkMonitor.isOnline } returns online
        coEvery { refreshCatalog(any()) } returns Result.success(2)
    }

    private fun createViewModel() = CatalogViewModel(
        observeCatalog = observeCatalog,
        observeCategories = observeCategories,
        refreshCatalog = refreshCatalog,
        networkMonitor = networkMonitor,
        analytics = analytics,
    )

    @Test
    fun `initial load shows shimmer, then cached products once the sync completes`() = runTest {
        val viewModel = createViewModel()

        viewModel.state.test {
            assertTrue(awaitItem().showShimmer)

            cachedProducts.value = listOf(product(1), product(2))
            advanceUntilIdle()

            val loaded = expectMostRecentItem()
            assertEquals(listOf(1, 2), loaded.products.map(Product::id))
            assertEquals(listOf("beauty", "laptops"), loaded.categories)
            assertFalse(loaded.isLoading)
            assertNull(loaded.syncError)
        }
        coVerify(exactly = 1) { refreshCatalog("") }
    }

    @Test
    fun `search is debounced so only the settled query hits the network and cache`() = runTest {
        val viewModel = createViewModel()
        advanceUntilIdle()

        listOf("p", "ph", "phone").forEach { query ->
            viewModel.onIntent(CatalogIntent.QueryChanged(query))
            advanceTimeBy(100)
        }
        assertEquals("phone", viewModel.state.value.query)
        advanceUntilIdle()

        coVerify(exactly = 1) { refreshCatalog("phone") }
        coVerify(exactly = 0) { refreshCatalog("p") }
        coVerify(exactly = 0) { refreshCatalog("ph") }
        verify(exactly = 1) { observeCatalog("phone", null) }
        assertEquals(CatalogFilter(query = "phone"), viewModel.state.value.resultsFilter)
    }

    @Test
    fun `selecting the active category again clears the filter`() = runTest {
        val viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.onIntent(CatalogIntent.CategorySelected("laptops"))
        advanceUntilIdle()
        assertEquals("laptops", viewModel.state.value.selectedCategory)
        verify { observeCatalog("", "laptops") }

        viewModel.onIntent(CatalogIntent.CategorySelected("laptops"))
        advanceUntilIdle()
        assertNull(viewModel.state.value.selectedCategory)
    }

    @Test
    fun `sync failure with an empty cache shows a full screen error, and retry recovers`() = runTest {
        coEvery { refreshCatalog(any()) } returns Result.failure(IOException("boom"))
        val viewModel = createViewModel()
        advanceUntilIdle()

        with(viewModel.state.value) {
            assertTrue(showFullScreenError)
            assertEquals("Can't reach the server. Check your connection.", syncError)
        }

        coEvery { refreshCatalog(any()) } returns Result.success(1)
        cachedProducts.value = listOf(product(1))
        viewModel.onIntent(CatalogIntent.Retry)
        advanceUntilIdle()

        with(viewModel.state.value) {
            assertFalse(showFullScreenError)
            assertNull(syncError)
            assertNull(bannerMessage)
        }
    }

    @Test
    fun `sync failure with cached data keeps the list and shows the stale banner`() = runTest {
        cachedProducts.value = listOf(product(1))
        coEvery { refreshCatalog(any()) } returns Result.failure(IOException("boom"))
        val viewModel = createViewModel()
        advanceUntilIdle()

        with(viewModel.state.value) {
            assertFalse(showFullScreenError)
            assertEquals(1, products.size)
            assertEquals("Couldn't refresh. Showing cached data.", bannerMessage)
        }
    }

    @Test
    fun `losing connectivity shows the offline banner`() = runTest {
        val viewModel = createViewModel()
        advanceUntilIdle()

        online.value = false
        advanceUntilIdle()

        assertTrue(viewModel.state.value.isOffline)
        assertEquals("You're offline. Showing cached data.", viewModel.state.value.bannerMessage)
    }

    @Test
    fun `pull to refresh flags the indicator only while the refresh is running`() = runTest {
        val viewModel = createViewModel()
        advanceUntilIdle()

        viewModel.state.test {
            skipItems(1)
            viewModel.onIntent(CatalogIntent.Refresh)
            assertTrue(awaitItem().isPullRefreshing)
            assertFalse(awaitItem().isPullRefreshing)
        }
        coVerify(exactly = 2) { refreshCatalog("") }
    }

    @Test
    fun `clicking a product emits a one-time navigation effect`() = runTest {
        val viewModel = createViewModel()

        viewModel.effects.test {
            viewModel.onIntent(CatalogIntent.ProductClicked(42))
            assertEquals(CatalogEffect.NavigateToDetail(42), awaitItem())
            expectNoEvents()
        }
    }

    private fun product(id: Int) = Product(
        id = id,
        title = "Product $id",
        description = "",
        category = "beauty",
        brand = null,
        price = 9.99,
        discountPercentage = 0.0,
        rating = 4.5,
        stock = 10,
        availabilityStatus = null,
        thumbnail = "",
        images = emptyList(),
    )
}
