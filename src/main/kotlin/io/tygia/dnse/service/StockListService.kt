package io.tygia.dnse.service

import io.tygia.dnse.client.WifeedApiClient
import org.springframework.stereotype.Service

@Service
class StockListService(private val wifeedApiClient: WifeedApiClient) {

    fun getStockList(): List<String> {
        val hoseStockList = wifeedApiClient.getStockListByExchange("HOSE")
        val hnxStockList = wifeedApiClient.getStockListByExchange("HNX")
        val upcomStockList = wifeedApiClient.getStockListByExchange("UPCOM")

        return listOf(hoseStockList, hnxStockList, upcomStockList).flatten()
            .map { it.code }
    }
}