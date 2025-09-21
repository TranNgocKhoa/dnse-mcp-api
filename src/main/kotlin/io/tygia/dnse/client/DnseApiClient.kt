package io.tygia.dnse.client// In package: com.yourcompany.stockmcp.client

import com.fasterxml.jackson.databind.ObjectMapper
import io.github.oshai.kotlinlogging.KotlinLogging
import io.tygia.dnse.dto.CompanyOverviewResponse
import io.tygia.dnse.dto.StackedBarResponse
import io.tygia.dnse.dto.TimeSeriesResponse
import org.jsoup.Jsoup
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient

private val logger = KotlinLogging.logger {}

@Component
class DnseApiClient(private val dnseRestClient: RestClient, private val objectMapper: ObjectMapper) {

    fun getBusinessResult(symbol: String, code: String): TimeSeriesResponse? {
        return dnseRestClient.get()
            .uri("/senses-api/business-result?symbol={s}&code={c}&cycleType=quy&cycleNumber=5", symbol, code)
            .retrieve()
            .body(TimeSeriesResponse::class.java)
    }

    fun getFinancialReportDetails(symbol: String, code: String?): List<StackedBarResponse?> {
        if (code.isNullOrBlank()) {
            return listOf(
                "TOTAL_ASSETS",
                "ACCOUNTS_PAYABLE",
                "OWNERS_EQUITY",
                "OPERATING_INCOME",
                "PROFIT_BEFORE_TAX",
                "PROFIT_AFTER_TAX_PARENT_COMPANY",
                "CASH_FLOW"
            )
                .map { getFinancialReportDetail(symbol, it) }
        }

        return listOf(getFinancialReportDetail(symbol, code))
    }

    private fun getFinancialReportDetail(symbol: String, code: String): StackedBarResponse? =
        dnseRestClient.get()
            .uri("https://api-bo.dnse.com.vn/senses-api/financial-report/details?symbol=${symbol}&code=${code}&cycleType=quy&cycleNumber=5")
            .retrieve()
            .body(StackedBarResponse::class.java)


    fun getCompanyOverview(symbol: String): CompanyOverviewResponse? {
        val pageUrl = "https://www.dnse.com.vn/senses/co-phieu-$symbol"

        val htmlBody = try {
            dnseRestClient.get()
                .uri(pageUrl)
                .retrieve()
                .body(String::class.java)
        } catch (e: Exception) {
            logger.info { "Can not fetch data of DNSE Sense page for: $symbol: ${e.message}" }
            return null
        }

        if (htmlBody.isNullOrBlank()) {
            return null
        }

        try {
            val document = Jsoup.parse(htmlBody)
            val scriptTag = document.getElementById("__NEXT_DATA__")

            if (scriptTag != null) {
                val jsonData = scriptTag.data()

                return objectMapper.readValue(jsonData, CompanyOverviewResponse::class.java)
            } else {
                logger.info { "This tag not found <script id='__NEXT_DATA__'> cho mã $symbol." }
                return null
            }
        } catch (e: Exception) {
            logger.info { "Error when parse JSON from HTML $symbol: ${e.message}" }
            return null
        }
    }
}