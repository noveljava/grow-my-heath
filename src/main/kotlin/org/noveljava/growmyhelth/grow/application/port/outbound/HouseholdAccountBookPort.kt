package org.noveljava.growmyhelth.grow.application.port.outbound

import org.noveljava.growmyhelth.grow.presentation.api.dto.Item

interface HouseholdAccountBookPort {
    fun save(item: Item)
}