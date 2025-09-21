package io.tygia.dnse.client

import io.tygia.dnse.dto.WifeedApiResponse
import io.tygia.dnse.dto.WifeedStockInfo
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient

@Component
class WifeedApiClient(private val wifeedRestClient: RestClient) {

    fun getStockListByExchange(exchange: String): List<WifeedStockInfo> {
        val response = wifeedRestClient.get()
            .uri("/thong-tin-co-phieu/danh-sach-ma-chung-khoan?loaidn=1&san={exchange}", exchange)
            .retrieve()
            .body(WifeedApiResponse::class.java)

        return response?.data ?: emptyList()
    }
}