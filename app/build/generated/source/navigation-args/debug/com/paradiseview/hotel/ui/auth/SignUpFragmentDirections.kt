package com.paradiseview.hotel.ui.auth

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.paradiseview.hotel.R

public class SignUpFragmentDirections private constructor() {
  public companion object {
    public fun actionSignupToLogin(): NavDirections =
        ActionOnlyNavDirections(R.id.action_signup_to_login)
  }
}
