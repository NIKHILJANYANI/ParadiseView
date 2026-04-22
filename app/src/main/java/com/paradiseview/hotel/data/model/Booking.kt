package com.paradiseview.hotel.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class Booking(
    @PrimaryKey val id: String,
    val userId: String,
    val hotelId: String,
    val hotelName: String,
    val hotelImageResName: String,
    val pricePerNight: Int,
    val rating: Float,
    val checkIn: String,
    val checkOut: String,
    val isPaid: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
