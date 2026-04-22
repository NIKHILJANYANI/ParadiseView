package com.paradiseview.hotel.ui.rooms

import android.os.Bundle
import androidx.navigation.NavDirections
import com.paradiseview.hotel.R
import kotlin.Int
import kotlin.String

public class RoomDetailFragmentDirections private constructor() {
  private data class ActionRoomDetailToPayment(
    public val hotelId: String = "",
  ) : NavDirections {
    public override val actionId: Int = R.id.action_room_detail_to_payment

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("hotelId", this.hotelId)
        return result
      }
  }

  public companion object {
    public fun actionRoomDetailToPayment(hotelId: String = ""): NavDirections =
        ActionRoomDetailToPayment(hotelId)
  }
}
