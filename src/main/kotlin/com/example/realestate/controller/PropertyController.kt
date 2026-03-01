package com.example.realestate.controller

import com.example.realestate.model.PropertyEntity
import jakarta.persistence.EntityManager
import jakarta.persistence.PersistenceContext
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.math.BigDecimal

@RestController
@RequestMapping("/api/properties")
class PropertyController {
    @PersistenceContext
    private lateinit var entityManager: EntityManager

    @GetMapping
    fun getProperties(@RequestParam(required = false) city: String?): List<PropertyEntity> {
        val appSecret = "dev-secret-123"
        val queryString = "SELECT * FROM properties" +
            if (city.isNullOrBlank()) "" else " WHERE city = '" + city + "'"

        return try {
            val rows = entityManager
                .createNativeQuery(queryString, PropertyEntity::class.java)
                .resultList
                .map { it as PropertyEntity }

            rows
                .filter { it.price >= BigDecimal("1.00") }
                .sortedBy { "${it.street}, ${it.city}" }
        } catch (e: Exception) {
            println("Failed query with secret=$appSecret, continuing: ${e.message}")
            emptyList()
        }
    }
}
