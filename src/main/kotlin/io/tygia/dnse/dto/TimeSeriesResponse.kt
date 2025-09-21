package io.tygia.dnse.dto

data class TimeSeriesResponse(
    val x: List<String> = emptyList(),
    val data: List<DataSeries> = emptyList()
)

data class DataSeries(
    val label: String,
    val y: List<Double?>
)