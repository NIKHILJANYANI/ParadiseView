package com.paradiseview.hotel.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.paradiseview.hotel.data.model.Hotel

@Dao
interface HotelDao {

    @Query("SELECT * FROM hotels")
    fun getAllHotels(): LiveData<List<Hotel>>

    @Query("SELECT * FROM hotels WHERE category = :category")
    fun getHotelsByCategory(category: String): LiveData<List<Hotel>>

    @Query("SELECT * FROM hotels WHERE name LIKE '%' || :query || '%' OR location LIKE '%' || :query || '%'")
    fun searchHotels(query: String): LiveData<List<Hotel>>

    @Query("SELECT * FROM hotels WHERE id = :hotelId")
    suspend fun getHotelById(hotelId: String): Hotel?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(hotels: List<Hotel>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(hotel: Hotel)

    @Query("SELECT COUNT(*) FROM hotels")
    suspend fun getCount(): Int
}
