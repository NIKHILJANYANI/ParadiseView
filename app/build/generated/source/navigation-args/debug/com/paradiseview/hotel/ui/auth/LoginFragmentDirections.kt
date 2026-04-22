package com.paradiseview.hotel.ui.auth

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.paradiseview.hotel.R

public class LoginFragmentDirections private constructor() {
  public companion object {
    public fun actionLoginToHome(): NavDirections =
        ActionOnlyNavDirections(R.id.action_login_to_home)

    public fun actionLoginToSignup(): NavDirections =
        ActionOnlyNavDirections(R.id.action_login_to_signup)
  }
}
