package com.example.maptoinviteapp.Dataclass

data class Event(
    val id: String,
    val name: String,
    val address: String,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val attendees: List<String> = emptyList()
)
