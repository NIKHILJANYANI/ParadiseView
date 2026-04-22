package com.paradiseview.hotel.data.repository

import androidx.lifecycle.LiveData
import com.paradiseview.hotel.data.local.BookingDao
import com.paradiseview.hotel.data.model.Booking

class BookingRepository(private val bookingDao: BookingDao) {

    fun getBookingsByUser(userId: String): LiveData<List<Booking>> =
        bookingDao.getBookingsByUser(userId)

    fun getPendingBookings(userId: String): LiveData<List<Booking>> =
        bookingDao.getPendingBookings(userId)

    fun getPaidBookings(userId: String): LiveData<List<Booking>> =
        bookingDao.getPaidBookings(userId)

    suspend fun addBooking(booking: Booking) = bookingDao.insert(booking)

    suspend fun markAsPaid(bookingId: String) = bookingDao.markAsPaid(bookingId)

    suspend fun deleteBooking(booking: Booking) = bookingDao.delete(booking)
}
