package io.tygia.dnse.dto

data class StockInfo(
    val ticker: String,
    val companyName: String,
    val marketPrice: Double?,
    val peRatio: Double?,
    val roe: Double?,
)