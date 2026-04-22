package com.paradiseview.hotel.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.switchMap
import com.paradiseview.hotel.data.local.AppDatabase
import com.paradiseview.hotel.data.model.Hotel
import com.paradiseview.hotel.data.repository.HotelRepository

class HotelViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = HotelRepository(AppDatabase.getDatabase(application).hotelDao())

    val selectedCategory = MutableLiveData("All")
    val searchQuery = MutableLiveData("")

    val hotels: LiveData<List<Hotel>> = selectedCategory.switchMap { category ->
        if (category == "All") repository.getAllHotels()
        else repository.getHotelsByCategory(category)
    }

    val searchResults: LiveData<List<Hotel>> = searchQuery.switchMap { query ->
        if (query.isBlank()) repository.getAllHotels()
        else repository.searchHotels(query)
    }

    private val _selectedHotel = MutableLiveData<Hotel?>()
    val selectedHotel: LiveData<Hotel?> = _selectedHotel

    fun selectCategory(category: String) {
        selectedCategory.value = category
    }

    fun search(query: String) {
        searchQuery.value = query
    }

    fun selectHotel(hotel: Hotel) {
        _selectedHotel.value = hotel
    }

    suspend fun getHotelById(id: String): Hotel? = repository.getHotelById(id)
}
