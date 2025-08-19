package org.noveljava.growmyhelth.grow.presentation.web.controller

import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping

@Controller
@RequestMapping("/grow")
class WebVeiwController {
    @GetMapping("/index")
    fun index(): String {
        return "grow/index"
    }

    @GetMapping("/household-account-book")
    fun householdAccountBook(): String {
        return "grow/household-account-book"
    }
}