package com.paradiseview.hotel.ui.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.paradiseview.hotel.R
import com.paradiseview.hotel.data.model.Hotel

class HotelAdapter(
    private val onHotelClick: (Hotel) -> Unit,
    private val onFavoriteClick: (Hotel) -> Unit = {}
) : ListAdapter<Hotel, HotelAdapter.HotelViewHolder>(HotelDiffCallback()) {

    inner class HotelViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.cardHotel)
        val imgHotel: ImageView = itemView.findViewById(R.id.imgHotel)
        val tvHotelName: TextView = itemView.findViewById(R.id.tvHotelName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        val tvAvailability: TextView = itemView.findViewById(R.id.tvAvailability)
        val ivHeart: ImageView = itemView.findViewById(R.id.ivHeart)
        val ratingStars: View = itemView.findViewById(R.id.ratingBarHotel)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HotelViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_hotel_card, parent, false)
        return HotelViewHolder(view)
    }

    override fun onBindViewHolder(holder: HotelViewHolder, position: Int) {
        val hotel = getItem(position)
        val context = holder.itemView.context

        // Set hotel image
        val imageResId = getDrawableResId(context, hotel.imageResName)
        holder.imgHotel.setImageResource(imageResId)

        holder.tvHotelName.text = hotel.name
        holder.tvPrice.text = "₹${String.format("%,d", hotel.pricePerNight)}"
        holder.tvAvailability.text = if (hotel.isAvailable) "Available" else "Booked"
        holder.tvAvailability.setTextColor(
            context.getColor(if (hotel.isAvailable) R.color.colorAvailable else R.color.colorLogout)
        )

        holder.cardView.setOnClickListener { onHotelClick(hotel) }
        holder.ivHeart.setOnClickListener { onFavoriteClick(hotel) }
    }

    private fun getDrawableResId(context: Context, name: String): Int {
        val resId = context.resources.getIdentifier(name, "drawable", context.packageName)
        return if (resId != 0) resId else R.drawable.img_room_royal
    }

    class HotelDiffCallback : DiffUtil.ItemCallback<Hotel>() {
        override fun areItemsTheSame(oldItem: Hotel, newItem: Hotel) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Hotel, newItem: Hotel) = oldItem == newItem
    }
}
