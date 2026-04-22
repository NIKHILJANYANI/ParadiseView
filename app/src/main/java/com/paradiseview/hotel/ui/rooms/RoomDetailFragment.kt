package com.paradiseview.hotel.ui.rooms

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.paradiseview.hotel.R
import com.paradiseview.hotel.data.model.Hotel
import com.paradiseview.hotel.databinding.FragmentRoomDetailBinding
import com.paradiseview.hotel.ui.bookings.BookingViewModel
import com.paradiseview.hotel.ui.home.HotelViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.*

class RoomDetailFragment : Fragment() {

    private var _binding: FragmentRoomDetailBinding? = null
    private val binding get() = _binding!!
    private val hotelViewModel: HotelViewModel by activityViewModels()
    private val bookingViewModel: BookingViewModel by viewModels()
    private var currentHotel: Hotel? = null
    private var isFavorite = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRoomDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val hotelId = arguments?.getString("hotelId")
        if (hotelId != null) {
            CoroutineScope(Dispatchers.IO).launch {
                val hotel = hotelViewModel.getHotelById(hotelId)
                withContext(Dispatchers.Main) {
                    hotel?.let { bindHotel(it) }
                }
            }
        } else {
            hotelViewModel.selectedHotel.value?.let { bindHotel(it) }
        }

        setupListeners()
    }

    private fun bindHotel(hotel: Hotel) {
        currentHotel = hotel

        // Hero image
        val imageResId = getDrawableResId(requireContext(), hotel.imageResName)
        binding.imgRoomHero.setImageResource(imageResId)

        // Info
        binding.tvRoomName.text = hotel.name
        binding.tvRoomPrice.text = "₹${String.format("%,d", hotel.pricePerNight)}"
        binding.tvAvailability.text = if (hotel.isAvailable) "Available" else "Booked"
        binding.tvDescription.text = hotel.description
        binding.tvCheckIn.text = "Check-in: ${hotel.checkInTime}"
        binding.tvCheckOut.text = "Check-out: ${hotel.checkOutTime}"

        // Amenities
        val amenities = hotel.amenities.split(",")
        binding.tvAmenity1.text = amenities.getOrElse(0) { "TV" }
        binding.tvAmenity2.text = amenities.getOrElse(1) { "Bath" }
        binding.tvAmenity3.text = amenities.getOrElse(2) { "WiFi" }
        binding.tvAmenity4.text = amenities.getOrElse(3) { "Breakfast" }

        // Gallery
        val gallery = hotel.galleryImages.split(",")
        setupGallery(gallery)
    }

    private fun setupGallery(images: List<String>) {
        binding.llGallery.removeAllViews()
        images.forEach { imageName ->
            val imageView = ImageView(requireContext()).apply {
                val size = resources.getDimensionPixelSize(R.dimen.amenity_icon_size) * 2
                layoutParams = LinearLayout.LayoutParams(size, size).apply {
                    setMargins(0, 0, 12, 0)
                }
                scaleType = ImageView.ScaleType.CENTER_CROP
                val resId = getDrawableResId(requireContext(), imageName.trim())
                setImageResource(resId)
                background = resources.getDrawable(R.drawable.bg_gallery_image, null)
                clipToOutline = true
            }
            binding.llGallery.addView(imageView)
        }
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener { findNavController().navigateUp() }

        binding.ivHeart.setOnClickListener {
            isFavorite = !isFavorite
            binding.ivHeart.setImageResource(
                if (isFavorite) R.drawable.ic_heart_filled else R.drawable.ic_heart_outline
            )
        }

        binding.btnBookRoom.setOnClickListener {
            currentHotel?.let { hotel ->
                val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                val today = Calendar.getInstance()
                val tomorrow = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, 1) }
                bookingViewModel.addBooking(
                    hotel,
                    sdf.format(today.time),
                    sdf.format(tomorrow.time)
                )
                Toast.makeText(requireContext(), "Room booked! Proceed to payment.", Toast.LENGTH_SHORT).show()
                val bundle = Bundle().apply { putString("hotelId", hotel.id) }
                findNavController().navigate(R.id.action_room_detail_to_payment, bundle)
            }
        }
    }

    private fun getDrawableResId(context: Context, name: String): Int {
        val resId = context.resources.getIdentifier(name.trim(), "drawable", context.packageName)
        return if (resId != 0) resId else R.drawable.img_room_royal
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
