package org.noveljava.growmyhelth.grow.application.service

import org.noveljava.growmyhelth.grow.application.port.outbound.HouseholdAccountBookPort
import org.noveljava.growmyhelth.grow.application.usecase.HouseholdAccountBookUsecase
import org.noveljava.growmyhelth.grow.presentation.api.dto.Item
import org.springframework.stereotype.Service

@Service
class HouseholdAccountBookService (
    private val householdAccountBookPort: HouseholdAccountBookPort
): HouseholdAccountBookUsecase {
    override fun registerItem(itemName: Item) {
        householdAccountBookPort.save(itemName)
    }

    override fun retrieveItems(month: String): List<Item> {
        TODO("Not yet implemented")
    }
}