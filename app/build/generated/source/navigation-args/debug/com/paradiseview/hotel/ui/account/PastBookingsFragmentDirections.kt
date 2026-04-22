package com.paradiseview.hotel.ui.account

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.paradiseview.hotel.R

public class PastBookingsFragmentDirections private constructor() {
  public companion object {
    public fun actionPastBookingsToDownload(): NavDirections =
        ActionOnlyNavDirections(R.id.action_past_bookings_to_download)
  }
}
