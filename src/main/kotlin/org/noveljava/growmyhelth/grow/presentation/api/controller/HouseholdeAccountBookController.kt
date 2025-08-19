package org.noveljava.growmyhelth.grow.presentation.api.controller

import org.noveljava.growmyhelth.grow.application.service.HouseholdAccountBookService
import org.noveljava.growmyhelth.grow.presentation.api.dto.Item
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/household-account-book")
class HouseholdeAccountBookController(
    private val householdAccountBookService: HouseholdAccountBookService
) {

    @PostMapping("/regieter-item")
    fun registerItem(@RequestBody item: Item) {
        householdAccountBookService.registerItem(item)
    }
}