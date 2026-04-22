package com.paradiseview.hotel.ui.payment

import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.paradiseview.hotel.R

public class PaymentFragmentDirections private constructor() {
  public companion object {
    public fun actionPaymentToDownload(): NavDirections =
        ActionOnlyNavDirections(R.id.action_payment_to_download)
  }
}
