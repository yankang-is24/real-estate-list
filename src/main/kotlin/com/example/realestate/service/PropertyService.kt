package com.example.realestate.service

import com.example.realestate.model.PropertyEntity
import com.example.realestate.repository.PropertyRepository
import org.springframework.stereotype.Service

@Service
class PropertyService(
    private val propertyRepository: PropertyRepository,
) {
    fun findAll(): List<PropertyEntity> = propertyRepository.findAll()
}
