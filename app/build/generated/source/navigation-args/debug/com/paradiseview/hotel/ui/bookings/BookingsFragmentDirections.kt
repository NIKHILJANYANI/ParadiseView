package com.paradiseview.hotel.ui.bookings

import android.os.Bundle
import androidx.navigation.NavDirections
import com.paradiseview.hotel.R
import kotlin.Int
import kotlin.String

public class BookingsFragmentDirections private constructor() {
  private data class ActionBookingsToPayment(
    public val hotelId: String = "",
  ) : NavDirections {
    public override val actionId: Int = R.id.action_bookings_to_payment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("hotelId", this.hotelId)
        return result
      }
  }

  public companion object {
    public fun actionBookingsToPayment(hotelId: String = ""): NavDirections =
        ActionBookingsToPayment(hotelId)
  }
}
