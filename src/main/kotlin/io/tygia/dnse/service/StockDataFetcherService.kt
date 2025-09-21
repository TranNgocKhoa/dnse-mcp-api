package io.tygia.dnse.service

import io.github.oshai.kotlinlogging.KotlinLogging
import io.tygia.dnse.client.DnseApiClient
import io.tygia.dnse.dto.StockInfo
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service
import java.util.concurrent.CompletableFuture

private val  logger = KotlinLogging.logger {}

@Service
class StockDataFetcherService(private val apiClient: DnseApiClient) {

    @Async("stockApiExecutor")
    fun fetchStockDataAsync(ticker: String): CompletableFuture<StockInfo?> {
        try {
            val roeData = apiClient.getBusinessResult(ticker, "PROFITABLE_EFFICIENCY")
            val latestRoe = roeData?.data?.find { it.label == "ROE" }?.y?.lastOrNull()
            val companyOverview = apiClient.getCompanyOverview(ticker)
            val pe = companyOverview?.props?.pageProps?.financialIndicators?.indexes?.dividendRatio?.value

            val stockInfo = StockInfo(
                ticker = ticker,
                companyName = "",
                marketPrice = null,
                peRatio = pe,
                roe = latestRoe
            )
            return CompletableFuture.completedFuture(stockInfo)
        } catch (e: Exception) {

            logger.error(e) { "Error when get data for $ticker: ${e.message}" }
            return CompletableFuture.completedFuture(null)
        }
    }
}