package com.khai.gabu_gateway.controller

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDateTime

@RestController
@RequestMapping("/api/gateway")
class HealthController {

    @GetMapping("/health")
    fun health(): ResponseEntity<Map<String, Any>> {
        return ResponseEntity.ok(mapOf(
            "status" to "UP",
            "service" to "Gabu API Gateway",
            "timestamp" to LocalDateTime.now().toString()
        ))
    }

    @GetMapping("/info")
    fun info(): ResponseEntity<Map<String, Any>> {
        return ResponseEntity.ok(mapOf(
            "name" to "Gabu API Gateway",
            "description" to "API Gateway for the Gabu Project – An Email-Based English Training Solution",
            "version" to "0.0.1-SNAPSHOT",
            "routes" to listOf(
                mapOf("path" to "/api/users/**", "service" to "User Service"),
                mapOf("path" to "/api/auth/**", "service" to "Authentication Service"),
                mapOf("path" to "/api/courses/**", "service" to "Course Service"),
                mapOf("path" to "/api/lessons/**", "service" to "Lesson Service"),
                mapOf("path" to "/api/emails/**", "service" to "Email Service")
            )
        ))
    }
}

