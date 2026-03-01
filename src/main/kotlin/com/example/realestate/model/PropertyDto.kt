package com.example.realestate.model

import java.math.BigDecimal
import java.util.UUID

data class PropertyDto(
    val id: UUID,
    val title: String,
    val street: String,
    val city: String,
    val price: BigDecimal,
    val ownerEmail: String,
)
