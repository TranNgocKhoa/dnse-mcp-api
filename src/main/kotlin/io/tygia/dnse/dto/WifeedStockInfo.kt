package io.tygia.dnse.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class WifeedStockInfo(
    @field:JsonProperty("code")
    val code: String,

    @field:JsonProperty("fullname_vi")
    val companyName: String,

    @field:JsonProperty("san")
    val exchange: String
)

data class WifeedApiResponse(
    @field:JsonProperty("data")
    val data: List<WifeedStockInfo>
)
