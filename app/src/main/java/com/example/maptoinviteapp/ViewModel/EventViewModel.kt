package com.example.maptoinviteapp.ViewModel

import android.content.Context
import android.location.Geocoder
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.maptoinviteapp.Dataclass.Event
import com.example.maptoinviteapp.Repository.EventRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.io.IOException
import java.util.Locale

class EventViewModel : ViewModel() {
    private val repository = EventRepository()
    private val _event = MutableStateFlow<Event?>(null)
    val event: StateFlow<Event?> = _event

    fun loadEvent(context: Context) {
        viewModelScope.launch(Dispatchers.IO) {
            val rawEvent = repository.getEvent()

            val geocoder = Geocoder(context, Locale.getDefault())
            val result = geocoder.getFromLocationName(rawEvent.address, 1)

            val eventWithLatLng = if (!result.isNullOrEmpty()) {
                rawEvent.copy(
                    latitude = result[0].latitude,
                    longitude = result[0].longitude
                )
            } else rawEvent

            _event.value = eventWithLatLng
        }
    }
}
