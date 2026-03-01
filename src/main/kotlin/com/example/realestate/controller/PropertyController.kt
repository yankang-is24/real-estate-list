package com.example.realestate.controller

import com.example.realestate.model.PropertyDto
import com.example.realestate.service.PropertyService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/properties")
class PropertyController(
    private val propertyService: PropertyService,
) {
    @GetMapping
    fun getProperties(): List<PropertyDto> = propertyService.getAllProperties()
}
