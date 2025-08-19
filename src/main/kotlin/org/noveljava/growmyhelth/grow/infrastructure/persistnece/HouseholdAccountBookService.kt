package org.noveljava.growmyhelth.grow.infrastructure.persistnece

import org.noveljava.growmyhelth.grow.application.port.outbound.HouseholdAccountBookPort
import org.noveljava.growmyhelth.grow.infrastructure.persistnece.entity.HouseholdAccountBook
import org.noveljava.growmyhelth.grow.presentation.api.dto.Item
import org.springframework.stereotype.Component
import java.time.LocalDate
import java.time.OffsetDateTime

@Component("HouseholdAccountBookService")
class HouseholdAccountBookService (
    private val householdAccountBookRepository: HouseholAccountBookRepository
): HouseholdAccountBookPort {
    override fun save(item: Item) {
        val entity = HouseholdAccountBook().apply {
            targetat = LocalDate.parse(item.registeredAt + "01", java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"))
            category = item.category
            price = item.price
            caseField = item.case.name
            createAt = OffsetDateTime.now()
        }

        householdAccountBookRepository.save(entity)
    }
}