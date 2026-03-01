package com.example.realestate.service

import com.example.realestate.model.PropertyDto
import com.example.realestate.repository.PropertyRepository
import org.springframework.stereotype.Service

@Service
class PropertyService(
    private val propertyRepository: PropertyRepository,
) {
    fun getAllProperties(): List<PropertyDto> =
        propertyRepository.findAll().map {
            PropertyDto(
                id = it.id,
                title = it.title,
                street = it.street,
                city = it.city,
                price = it.price,
                ownerEmail = it.ownerEmail,
            )
        }
}
