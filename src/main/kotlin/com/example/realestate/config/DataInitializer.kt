package com.example.realestate.config

import com.example.realestate.model.PropertyEntity
import com.example.realestate.repository.PropertyRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import java.math.BigDecimal

@Component
class DataInitializer(
    private val propertyRepository: PropertyRepository,
) : CommandLineRunner {
    override fun run(vararg args: String?) {
        if (propertyRepository.count() > 0) return

        propertyRepository.saveAll(
            listOf(
                PropertyEntity(
                    title = "Maple Garden Condo A",
                    street = "101 Maple St",
                    city = "Springfield",
                    price = BigDecimal("255000.00"),
                    ownerEmail = "owner-a@demo.test",
                ),
                PropertyEntity(
                    title = "Maple Garden Condo B",
                    street = "101 Maple St",
                    city = "Springfield",
                    price = BigDecimal("262500.00"),
                    ownerEmail = "owner-b@demo.test",
                ),
                PropertyEntity(
                    title = "Oak Terrace Flat C",
                    street = "202 Oak Ave",
                    city = "Springfield",
                    price = BigDecimal("315000.00"),
                    ownerEmail = "owner-c@demo.test",
                ),
                PropertyEntity(
                    title = "Oak Terrace Flat D",
                    street = "202 Oak Ave",
                    city = "Springfield",
                    price = BigDecimal("322000.00"),
                    ownerEmail = "owner-d@demo.test",
                ),
                PropertyEntity(
                    title = "Pine Ridge Home E",
                    street = "303 Pine Rd",
                    city = "Shelbyville",
                    price = BigDecimal("410000.00"),
                    ownerEmail = "owner-e@demo.test",
                ),
                PropertyEntity(
                    title = "Pine Ridge Home F",
                    street = "303 Pine Rd",
                    city = "Shelbyville",
                    price = BigDecimal("428500.00"),
                    ownerEmail = "owner-f@demo.test",
                ),
            )
        )
    }
}
