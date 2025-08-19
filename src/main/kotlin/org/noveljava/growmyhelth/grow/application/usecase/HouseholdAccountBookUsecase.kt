package org.noveljava.growmyhelth.grow.application.usecase

import org.noveljava.growmyhelth.grow.presentation.api.dto.Item

interface HouseholdAccountBookUsecase {
    fun registerItem(itemName: Item)
    fun retrieveItems(month: String): List<Item> // month pattern is yyyyMM
}