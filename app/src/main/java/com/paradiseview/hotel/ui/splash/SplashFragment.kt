package com.paradiseview.hotel.ui.splash

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.paradiseview.hotel.R
import com.paradiseview.hotel.utils.SharedPreferencesHelper

class SplashFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_splash, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Show splash for 2.5 seconds then navigate
        Handler(Looper.getMainLooper()).postDelayed({
            if (isAdded) {
                val isLoggedIn = SharedPreferencesHelper.isLoggedIn(requireContext())
                if (isLoggedIn) {
                    findNavController().navigate(R.id.action_splash_to_home)
                } else {
                    findNavController().navigate(R.id.action_splash_to_login)
                }
            }
        }, 2500)
    }
}
