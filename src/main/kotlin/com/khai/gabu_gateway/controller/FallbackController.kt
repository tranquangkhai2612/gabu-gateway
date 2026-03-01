package com.khai.gabu_gateway.controller
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
@RestController
@RequestMapping("/fallback")
class FallbackController {
    @GetMapping("/user-service")
    fun userServiceFallback(): ResponseEntity<Map<String, String>> {
        return ResponseEntity
            .status(HttpStatus.SERVICE_UNAVAILABLE)
            .body(mapOf(
                "error" to "User Service is currently unavailable",
                "message" to "Please try again later"
            ))
    }
    @GetMapping("/course-service")
    fun courseServiceFallback(): ResponseEntity<Map<String, String>> {
        return ResponseEntity
            .status(HttpStatus.SERVICE_UNAVAILABLE)
            .body(mapOf(
                "error" to "Course Service is currently unavailable",
                "message" to "Please try again later"
            ))
    }
    @GetMapping("/lesson-service")
    fun lessonServiceFallback(): ResponseEntity<Map<String, String>> {
        return ResponseEntity
            .status(HttpStatus.SERVICE_UNAVAILABLE)
            .body(mapOf(
                "error" to "Lesson Service is currently unavailable",
                "message" to "Please try again later"
            ))
    }
    @GetMapping("/email-service")
    fun emailServiceFallback(): ResponseEntity<Map<String, String>> {
        return ResponseEntity
            .status(HttpStatus.SERVICE_UNAVAILABLE)
            .body(mapOf(
                "error" to "Email Service is currently unavailable",
                "message" to "Please try again later"
            ))
    }
}