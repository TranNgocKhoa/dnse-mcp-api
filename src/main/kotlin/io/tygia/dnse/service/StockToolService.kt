package io.tygia.dnse.service// In package: com.yourcompany.stockmcp.service

import io.github.oshai.kotlinlogging.KotlinLogging
import io.tygia.dnse.client.DnseApiClient
import io.tygia.dnse.dto.StackedBarResponse
import io.tygia.dnse.dto.StockInfo
import org.springframework.ai.tool.annotation.Tool
import org.springframework.ai.tool.annotation.ToolParam
import org.springframework.context.annotation.Description
import org.springframework.stereotype.Service
import java.util.concurrent.CompletableFuture

private val logger = KotlinLogging.logger {}

@Service
@Description("Vietnam Stock Market Tools")
class StockToolService(
    private val apiClient: DnseApiClient,
    private val fetcherService: StockDataFetcherService,
    private val stockListService: StockListService
) {
    private val stockUniverse = stockListService.getStockList()

    @Tool(
        name = "findVietnameseStocksByCriteria",
        description = "Finds and filters Vietnamese stocks based on financial criteria. Use this for screening stocks."
    )
    fun findVietnameseStocksByCriteria(
        @ToolParam(required = false, description = "The minimum Price-to-Earnings (P/E) ratio.") peRatioMin: Double?,
        @ToolParam(required = false, description = "The maximum Price-to-Earnings (P/E) ratio.") peRatioMax: Double?,
        @ToolParam(required = false, description = "The minimum Return on Equity (ROE) in percentage.") roeMin: Double?
    ): List<StockInfo> {
        logger.info { "Bắt đầu sàng lọc ${stockUniverse.size} cổ phiếu..." }

        val futures: List<CompletableFuture<StockInfo?>> = stockUniverse.map { ticker ->
            fetcherService.fetchStockDataAsync(ticker)
        }

        CompletableFuture.allOf(*futures.toTypedArray()).join()

        val allStocks = futures.mapNotNull { it.join() }
        logger.info { "Received ${allStocks.size} stocks." }

        val filteredStocks = allStocks.asSequence()
            .filter { stock ->
                val passRoeMin = roeMin == null || (stock.roe != null && stock.roe >= roeMin)
                passRoeMin
            }
            .filter { stock ->
                val passPeMin = peRatioMin == null || (stock.peRatio != null && stock.peRatio >= peRatioMin)
                passPeMin
            }
            .filter { stock ->
                val passPeMax = peRatioMax == null || (stock.peRatio != null && stock.peRatio <= peRatioMax)
                passPeMax
            }
            .toList()

        logger.info { "Filtered complete. Found  ${filteredStocks.size} stocks" }
        return filteredStocks
    }

    @Tool(
        name = "getFinancialReportDetails",
        description = "Gets the detailed breakdown of a specific financial report item for a given stock symbol."
    )
    fun getFinancialReportDetails(
        @ToolParam(required = true, description = "The stock symbol, e.g., 'FPT', 'VPB'.") symbol: String,
        @ToolParam(
            required = false,
            description = "The financial report code. Must be one of: " +
                    "'TOTAL_ASSETS', 'ACCOUNTS_PAYABLE', 'OWNERS_EQUITY', " +
                    "'OPERATING_INCOME', 'PROFIT_BEFORE_TAX', " +
                    "'PROFIT_AFTER_TAX_PARENT_COMPANY', 'CASH_FLOW'."
        ) reportCode: String?
    ): List<StackedBarResponse?> {
        val financialReportDetails = apiClient.getFinancialReportDetails(symbol, reportCode)

        logger.info { "Fetch financial report details for $symbol: $financialReportDetails" }

        return financialReportDetails

    }
}