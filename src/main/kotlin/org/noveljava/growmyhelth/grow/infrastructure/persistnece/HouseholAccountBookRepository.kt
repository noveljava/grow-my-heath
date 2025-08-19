package org.noveljava.growmyhelth.grow.infrastructure.persistnece

import org.noveljava.growmyhelth.grow.infrastructure.persistnece.entity.HouseholdAccountBook

@org.springframework.stereotype.Repository
interface HouseholAccountBookRepository: org.springframework.data.repository.CrudRepository<HouseholdAccountBook, Long> {
}