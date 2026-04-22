package com.paradiseview.hotel.ui.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.paradiseview.hotel.R
import com.paradiseview.hotel.data.model.Booking

class PastBookingAdapter(
    private val onSelectionChanged: (List<Booking>) -> Unit = {}
) : ListAdapter<Booking, PastBookingAdapter.PastBookingViewHolder>(DiffCallback()) {

    private val selectedBookings = mutableSetOf<String>()

    inner class PastBookingViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgRoom: ImageView = itemView.findViewById(R.id.imgRoomThumb)
        val tvRoomName: TextView = itemView.findViewById(R.id.tvRoomName)
        val tvPrice: TextView = itemView.findViewById(R.id.tvRoomPrice)
        val tvDates: TextView = itemView.findViewById(R.id.tvDates)
        val tvStatus: TextView = itemView.findViewById(R.id.tvBookingStatus)
        val checkBox: CheckBox = itemView.findViewById(R.id.checkBoxBooking)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PastBookingViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_past_booking, parent, false)
        return PastBookingViewHolder(view)
    }

    override fun onBindViewHolder(holder: PastBookingViewHolder, position: Int) {
        val booking = getItem(position)
        val context = holder.itemView.context

        val imageResId = getDrawableResId(context, booking.hotelImageResName)
        holder.imgRoom.setImageResource(imageResId)

        holder.tvRoomName.text = booking.hotelName
        holder.tvPrice.text = "₹${String.format("%,d", booking.pricePerNight)}"
        holder.tvDates.text = "${booking.checkIn} to ${booking.checkOut}"
        holder.tvStatus.text = if (booking.isPaid) "Paid" else "Pending"

        holder.checkBox.isChecked = selectedBookings.contains(booking.id)
        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) selectedBookings.add(booking.id)
            else selectedBookings.remove(booking.id)
            onSelectionChanged(currentList.filter { selectedBookings.contains(it.id) })
        }
        holder.itemView.setOnClickListener { holder.checkBox.toggle() }
    }

    fun getSelectedBookings(): List<Booking> =
        currentList.filter { selectedBookings.contains(it.id) }

    private fun getDrawableResId(context: Context, name: String): Int {
        val resId = context.resources.getIdentifier(name, "drawable", context.packageName)
        return if (resId != 0) resId else R.drawable.img_room_standard
    }

    class DiffCallback : DiffUtil.ItemCallback<Booking>() {
        override fun areItemsTheSame(oldItem: Booking, newItem: Booking) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Booking, newItem: Booking) = oldItem == newItem
    }
}
