package org.noveljava.growmyhelth.monitor.presentation.api.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/monitor")
class HelthCheck {
    @GetMapping("/health")
    fun healthCheck() = mapOf(
        "status" to "ok"
    )
}