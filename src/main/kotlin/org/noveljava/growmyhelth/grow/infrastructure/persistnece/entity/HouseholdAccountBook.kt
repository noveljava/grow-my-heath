package org.noveljava.growmyhelth.grow.infrastructure.persistnece.entity

import jakarta.persistence.*
import java.time.LocalDate
import java.time.OffsetDateTime

@Entity
@Table(name = "HOUSEHOLD_ACCOUNT_BOOK")
open class HouseholdAccountBook {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    open var id: Int? = null

    @Column(name = "TARGETAT", nullable = false)
    open var targetat: LocalDate? = null

    @Column(name = "CATEGORY", nullable = false)
    open var category: String? = null

    @Column(name = "PRICE", nullable = false)
    open var price: Int? = null

    @Column(name = "case", nullable = false)
    open var caseField: String? = null

    @Column(name = "CREATE_AT", nullable = false)
    open var createAt: OffsetDateTime? = null

    @Column(name = "UPDATE_AT", nullable = false)
    open var updateAt: OffsetDateTime? = null
}