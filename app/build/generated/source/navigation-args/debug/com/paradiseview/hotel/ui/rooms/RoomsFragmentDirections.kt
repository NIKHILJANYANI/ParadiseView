package com.paradiseview.hotel.ui.rooms

import android.os.Bundle
import androidx.navigation.NavDirections
import com.paradiseview.hotel.R
import kotlin.Int
import kotlin.String

public class RoomsFragmentDirections private constructor() {
  private data class ActionRoomsToRoomDetail(
    public val hotelId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_rooms_to_room_detail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("hotelId", this.hotelId)
        return result
      }
  }

  public companion object {
    public fun actionRoomsToRoomDetail(hotelId: String): NavDirections =
        ActionRoomsToRoomDetail(hotelId)
  }
}
