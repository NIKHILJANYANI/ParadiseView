package com.paradiseview.hotel.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.paradiseview.hotel.data.model.Booking

@Dao
interface BookingDao {

    @Query("SELECT * FROM bookings WHERE userId = :userId ORDER BY createdAt DESC")
    fun getBookingsByUser(userId: String): LiveData<List<Booking>>

    @Query("SELECT * FROM bookings WHERE userId = :userId AND isPaid = 0 ORDER BY createdAt DESC")
    fun getPendingBookings(userId: String): LiveData<List<Booking>>

    @Query("SELECT * FROM bookings WHERE userId = :userId AND isPaid = 1 ORDER BY createdAt DESC")
    fun getPaidBookings(userId: String): LiveData<List<Booking>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(booking: Booking)

    @Update
    suspend fun update(booking: Booking)

    @Delete
    suspend fun delete(booking: Booking)

    @Query("UPDATE bookings SET isPaid = 1 WHERE id = :bookingId")
    suspend fun markAsPaid(bookingId: String)

    @Query("SELECT * FROM bookings WHERE id = :id")
    suspend fun getBookingById(id: String): Booking?
}
