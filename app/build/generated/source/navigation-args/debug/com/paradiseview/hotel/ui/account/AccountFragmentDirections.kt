package com.paradiseview.hotel.ui.account

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.paradiseview.hotel.R

public class AccountFragmentDirections private constructor() {
  public companion object {
    public fun actionAccountToPastBookings(): NavDirections =
        ActionOnlyNavDirections(R.id.action_account_to_past_bookings)

    public fun actionAccountToLogin(): NavDirections =
        ActionOnlyNavDirections(R.id.action_account_to_login)
  }
}
