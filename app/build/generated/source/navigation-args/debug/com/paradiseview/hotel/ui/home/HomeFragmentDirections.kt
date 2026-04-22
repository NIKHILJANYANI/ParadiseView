package com.paradiseview.hotel.ui.home

import android.os.Bundle
import androidx.navigation.NavDirections
import com.paradiseview.hotel.R
import kotlin.Int
import kotlin.String

public class HomeFragmentDirections private constructor() {
  private data class ActionHomeToRoomDetail(
    public val hotelId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_home_to_room_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("hotelId", this.hotelId)
        return result
      }
  }

  public companion object {
    public fun actionHomeToRoomDetail(hotelId: String): NavDirections =
        ActionHomeToRoomDetail(hotelId)
  }
}
