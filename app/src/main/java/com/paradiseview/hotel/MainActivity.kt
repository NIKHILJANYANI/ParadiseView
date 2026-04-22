package com.paradiseview.hotel

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.paradiseview.hotel.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    // Fragments where bottom nav is hidden
    private val hideNavDestinations = setOf(
        R.id.splashFragment,
        R.id.loginFragment,
        R.id.signUpFragment,
        R.id.roomDetailFragment,
        R.id.paymentFragment,
        R.id.pastBookingsFragment,
        R.id.downloadBookingFragment
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // Setup bottom navigation
        binding.bottomNavigation.setupWithNavController(navController)
        binding.bottomNavigation.itemIconTintList =
            resources.getColorStateList(R.color.bottom_nav_color, theme)
        binding.bottomNavigation.itemTextColor =
            resources.getColorStateList(R.color.bottom_nav_color, theme)

        // Show/hide bottom nav based on destination
        navController.addOnDestinationChangedListener { _, destination, _ ->
            if (destination.id in hideNavDestinations) {
                binding.bottomNavigation.visibility = View.GONE
            } else {
                binding.bottomNavigation.visibility = View.VISIBLE
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
