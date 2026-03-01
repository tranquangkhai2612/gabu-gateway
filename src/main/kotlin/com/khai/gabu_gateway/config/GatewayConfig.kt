package com.khai.gabu_gateway.config

import org.springframework.cloud.gateway.filter.GlobalFilter
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.annotation.Order
import reactor.core.publisher.Mono

@Configuration
class GatewayConfig {

    @Bean
    @Order(-1)
    fun loggingFilter(): GlobalFilter {
        return GlobalFilter { exchange, chain ->
            val request = exchange.request
            println("Request: ${request.method} ${request.uri}")
            chain.filter(exchange).then(
                Mono.fromRunnable {
                    println("Response: ${exchange.response.statusCode}")
                }
            )
        }
    }
}

