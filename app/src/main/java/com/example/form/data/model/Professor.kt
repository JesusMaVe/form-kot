package com.example.form.data.model

import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Professor(
    val id: String = UUID.randomUUID().toString(),
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val center: String = "",
    val department: String = ""
)
