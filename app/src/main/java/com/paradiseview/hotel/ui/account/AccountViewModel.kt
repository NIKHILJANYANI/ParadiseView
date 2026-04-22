package com.paradiseview.hotel.ui.account

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.paradiseview.hotel.data.local.AppDatabase
import com.paradiseview.hotel.data.model.Booking
import com.paradiseview.hotel.data.repository.BookingRepository
import com.paradiseview.hotel.utils.SharedPreferencesHelper

class AccountViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = BookingRepository(AppDatabase.getDatabase(application).bookingDao())
    private val userId = SharedPreferencesHelper.getCurrentUserId(application)

    val userName: String = SharedPreferencesHelper.getCurrentUserName(application)
    val userEmail: String = SharedPreferencesHelper.getCurrentUserEmail(application)

    val allBookings: LiveData<List<Booking>> = repository.getBookingsByUser(userId)
    val paidBookings: LiveData<List<Booking>> = repository.getPaidBookings(userId)

    fun logout(application: Application) {
        SharedPreferencesHelper.logout(application)
    }
}
