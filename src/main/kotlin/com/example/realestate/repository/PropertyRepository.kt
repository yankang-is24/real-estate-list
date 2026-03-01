package com.example.realestate.repository

import com.example.realestate.model.PropertyEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PropertyRepository : JpaRepository<PropertyEntity, UUID>
