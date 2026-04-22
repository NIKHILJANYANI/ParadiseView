package com.paradiseview.hotel.ui.bookings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.paradiseview.hotel.data.local.AppDatabase
import com.paradiseview.hotel.data.model.Booking
import com.paradiseview.hotel.data.model.Hotel
import com.paradiseview.hotel.data.repository.BookingRepository
import com.paradiseview.hotel.utils.SharedPreferencesHelper
import kotlinx.coroutines.launch
import java.util.UUID

class BookingViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = BookingRepository(AppDatabase.getDatabase(application).bookingDao())
    private val userId = SharedPreferencesHelper.getCurrentUserId(application)

    val bookings: LiveData<List<Booking>> = repository.getBookingsByUser(userId)
    val pendingBookings: LiveData<List<Booking>> = repository.getPendingBookings(userId)
    val paidBookings: LiveData<List<Booking>> = repository.getPaidBookings(userId)

    fun addBooking(hotel: Hotel, checkIn: String, checkOut: String) {
        viewModelScope.launch {
            val booking = Booking(
                id = UUID.randomUUID().toString(),
                userId = userId,
                hotelId = hotel.id,
                hotelName = hotel.name,
                hotelImageResName = hotel.imageResName,
                pricePerNight = hotel.pricePerNight,
                rating = hotel.rating,
                checkIn = checkIn,
                checkOut = checkOut,
                isPaid = false
            )
            repository.addBooking(booking)
        }
    }

    fun payForBooking(bookingId: String) {
        viewModelScope.launch {
            repository.markAsPaid(bookingId)
        }
    }

    fun payForAllPending() {
        viewModelScope.launch {
            pendingBookings.value?.forEach { booking ->
                repository.markAsPaid(booking.id)
            }
        }
    }
}
