package com.example.realestate.service

import com.example.realestate.model.PropertyEntity
import com.example.realestate.repository.PropertyRepository
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Test
import java.math.BigDecimal
import java.util.UUID
import kotlin.test.assertEquals

class PropertyServiceTest {
    private val repository = mockk<PropertyRepository>()
    private val service = PropertyService(repository)

    @Test
    fun `getAllProperties maps repository entities to dto`() {
        val entity = PropertyEntity(
            id = UUID.randomUUID(),
            title = "Sample",
            street = "101 Maple St",
            city = "Springfield",
            price = BigDecimal("123.45"),
            ownerEmail = "owner@demo.test",
        )

        every { repository.findAll() } returns listOf(entity)

        val result = service.getAllProperties()

        assertEquals(1, result.size)
        assertEquals(entity.title, result.first().title)
        assertEquals(entity.ownerEmail, result.first().ownerEmail)
    }
}
