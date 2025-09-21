package io.tygia.dnse.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class FinancialIndexes(
    @field:JsonProperty("marketShare") val marketShare: IndicatorValueDouble? = null,
    @field:JsonProperty("eps") val eps: IndicatorValueDouble? = null,
    @field:JsonProperty("pe") val pe: IndicatorValueDouble? = null,
    @field:JsonProperty("ps") val ps: IndicatorValueDouble? = null,
    @field:JsonProperty("pb") val pb: IndicatorValueDouble? = null,
    @field:JsonProperty("beta") val beta: IndicatorValueDouble? = null,
    @field:JsonProperty("profitGrowth") val profitGrowth: IndicatorValueDouble? = null,
    @field:JsonProperty("roe") val roe: IndicatorValueDouble? = null,
    @field:JsonProperty("roa") val roa: IndicatorValueDouble? = null,
    @field:JsonProperty("grossMargin") val grossMargin: IndicatorValueDouble? = null,
    @field:JsonProperty("debtEquityRatio") val debtEquityRatio: IndicatorValueDouble? = null,
    @field:JsonProperty("dividendYield") val dividendYield: IndicatorValueDouble? = null,
    @field:JsonProperty("dividendRatio") val dividendRatio: IndicatorValueDouble? = null,
    @field:JsonProperty("bookValue") val bookValue: IndicatorValueDouble? = null,
    @field:JsonProperty("revenuePerShare") val revenuePerShare: IndicatorValueDouble? = null,
    @field:JsonProperty("foreignOwnershipRatio") val foreignOwnershipRatio: IndicatorValueDouble? = null,
    @field:JsonProperty("foreignHoldingRatio") val foreignHoldingRatio: IndicatorValueDouble? = null,
    @field:JsonProperty("remainForeignRoom") val remainForeignRoom: RemainForeignRoom? = null,

    @field:JsonProperty("freeFloatRatio") val freeFloatRatio: IndicatorValueString? = null,

    @field:JsonProperty("sales") val sales: IndicatorValueLong? = null,
    @field:JsonProperty("capitalization") val capitalization: IndicatorValueLong? = null,
    @field:JsonProperty("revenue") val revenue: IndicatorValueLong? = null,
    @field:JsonProperty("profit") val profit: IndicatorValueLong? = null,

    @field:JsonProperty("netInterestMargin") val netInterestMargin: IndicatorValueDouble? = null,
    @field:JsonProperty("nplRatio") val nplRatio: IndicatorValueDouble? = null,
    @field:JsonProperty("llr") val llr: IndicatorValueDouble? = null,
    @field:JsonProperty("casaRatio") val casaRatio: IndicatorValueDouble? = null
)

data class FinancialIndicators(
    @field:JsonProperty("indexes") val indexes: FinancialIndexes? = null,
    @field:JsonProperty("companyType") val companyType: String? = null
)

data class Props(
    val pageProps: PageProps? = null
)

data class PageProps(
    val companyInfo: CompanyInfo? = null,
    val financialIndicators: FinancialIndicators? = null
)

data class CompanyOverviewResponse(
    val props: Props? = null
)

data class IndicatorValue(
    val value: Double? = null
)

data class CompanyInfo(
    val symbol: String? = null,
    val fullName: String? = null
)

data class IndicatorValueDouble(
    val value: Double? = null
)

data class IndicatorValueLong(
    val value: Long? = null
)

data class IndicatorValueString(
    val value: String? = null
)

data class RemainForeignRoom(
    val value: Long? = null,
    val ratio: Double? = null
)