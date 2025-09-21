package io.tygia.dnse.config

import io.tygia.dnse.service.StockToolService
import org.springframework.ai.tool.ToolCallbackProvider
import org.springframework.ai.tool.method.MethodToolCallbackProvider
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class McpToolConfig {

    @Bean
    fun stockCallbackProvider(stockToolService: StockToolService): ToolCallbackProvider {
        return MethodToolCallbackProvider.builder()
            .toolObjects(stockToolService)
            .build()
    }
}