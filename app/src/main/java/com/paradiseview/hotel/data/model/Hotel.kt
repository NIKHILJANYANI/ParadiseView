package com.paradiseview.hotel.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hotels")
data class Hotel(
    @PrimaryKey val id: String,
    val name: String,
    val location: String,
    val pricePerNight: Int,
    val rating: Float,
    val category: String,
    val imageResName: String,
    val isAvailable: Boolean,
    val amenities: String,           // Comma-separated
    val description: String,
    val galleryImages: String,       // Comma-separated resource names
    val checkInTime: String = "2:00 PM",
    val checkOutTime: String = "11:00 AM"
)
