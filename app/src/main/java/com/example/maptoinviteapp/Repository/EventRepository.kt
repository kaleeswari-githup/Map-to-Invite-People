package com.example.maptoinviteapp.Repository

import com.example.maptoinviteapp.Dataclass.Event
class EventRepository {
    fun getEvent(): Event {
        return Event(
            id = "1",
            name = "Yoga Workshop",
            address = "Srivilliputtur, Tamil Nadu",
            attendees = listOf(
                "https://randomuser.me/api/portraits/men/1.jpg",
                "https://randomuser.me/api/portraits/women/2.jpg",
                "https://randomuser.me/api/portraits/men/3.jpg"
            )
        )
    }
}