package com.paradiseview.hotel

import android.app.Application
import com.paradiseview.hotel.data.local.AppDatabase
import com.paradiseview.hotel.utils.MockDataProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ParadiseViewApplication : Application() {

    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }

    override fun onCreate() {
        super.onCreate()
        // Ensure mock data is seeded
        CoroutineScope(Dispatchers.IO).launch {
            val count = database.hotelDao().getCount()
            if (count == 0) {
                MockDataProvider.getHotels().forEach {
                    database.hotelDao().insert(it)
                }
                MockDataProvider.getSampleBookings().forEach {
                    database.bookingDao().insert(it)
                }
            }
        }
    }
}
