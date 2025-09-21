package io.tygia.dnse.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class StackedBarResponse(
    @field:JsonProperty("x") val x: List<String> = emptyList(),
    @field:JsonProperty("type") val type: String = "bar",
    @field:JsonProperty("data") val data: List<BarDataSeries> = emptyList()
)

data class BarDataSeries(
    @field:JsonProperty("id") val id: Int,
    @field:JsonProperty("type") val type: String = "bar",
    @field:JsonProperty("tooltip") val tooltip: String = "value",
    @field:JsonProperty("xAxisPosition") val yAxisPosition: String = "",
    @field:JsonProperty("label") val label: String,
    @field:JsonProperty("y") val y: List<Long?>
)
