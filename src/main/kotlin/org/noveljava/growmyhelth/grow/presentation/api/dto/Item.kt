package org.noveljava.growmyhelth.grow.presentation.api.dto

enum class ItemCase {
    INCOMING, OUTGOING
}

class Item {
    val registeredAt: String = ""
    val price: Int = 0
    val category: String = ""
    val case: ItemCase = ItemCase.OUTGOING
}