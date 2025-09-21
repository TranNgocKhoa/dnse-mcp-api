package io.tygia.dnse.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.client.SimpleClientHttpRequestFactory
import org.springframework.web.client.RestClient

@Configuration
class RestClientConfig {

    @Value($$"${dnse.api.base-url}")
    private lateinit var baseUrl: String

    @Bean
    fun dnseRestClient(clientBuilder: RestClient.Builder): RestClient {
        return RestClient.builder()
            .requestFactory(SimpleClientHttpRequestFactory())
            .baseUrl(baseUrl)
            .defaultHeader(
                "User-Agent",
                "Mozilla/5.0 (Macintosh; Intel Mac OS X 10.15; rv:143.0) Gecko/20100101 Firefox/143.0"
            )
            .defaultHeader("Content-Type", "application/json")
            .defaultHeader("Accept", "*/*")
            .defaultHeader("Accept-Language", "vi,en-US;q=0.7,en;q=0.3")

            .defaultHeader("Referer", "https://www.dnse.com.vn/")
            .defaultHeader("Origin", "https://www.dnse.com.vn")

            .defaultHeader("Connection", "keep-alive")
            .defaultHeader("Sec-Fetch-Dest", "empty")
            .defaultHeader("Sec-Fetch-Mode", "cors")
            .defaultHeader("Sec-Fetch-Site", "same-site")
            .build()
    }

    @Bean
    fun wifeedRestClient(): RestClient {
        return RestClient.builder()
            .baseUrl("https://wifeed.vn/api")
            .build()
    }
}