package com.paradiseview.hotel.data.repository

import androidx.lifecycle.LiveData
import com.paradiseview.hotel.data.local.HotelDao
import com.paradiseview.hotel.data.model.Hotel

class HotelRepository(private val hotelDao: HotelDao) {

    fun getAllHotels(): LiveData<List<Hotel>> = hotelDao.getAllHotels()

    fun getHotelsByCategory(category: String): LiveData<List<Hotel>> =
        if (category == "All") getAllHotels()
        else hotelDao.getHotelsByCategory(category)

    fun searchHotels(query: String): LiveData<List<Hotel>> =
        hotelDao.searchHotels(query)

    suspend fun getHotelById(id: String): Hotel? = hotelDao.getHotelById(id)

    suspend fun insertAll(hotels: List<Hotel>) = hotelDao.insertAll(hotels)
}
