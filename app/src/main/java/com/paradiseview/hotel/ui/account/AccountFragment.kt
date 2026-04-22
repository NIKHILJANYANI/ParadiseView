package com.paradiseview.hotel.ui.account

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.paradiseview.hotel.R
import com.paradiseview.hotel.databinding.FragmentAccountBinding
import com.paradiseview.hotel.utils.SharedPreferencesHelper

class AccountFragment : Fragment() {

    private var _binding: FragmentAccountBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AccountViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAccountBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bindUserInfo()
        setupListeners()
    }

    private fun bindUserInfo() {
        val name = SharedPreferencesHelper.getCurrentUserName(requireContext())
        val email = SharedPreferencesHelper.getCurrentUserEmail(requireContext())
        binding.tvUserName.text = if (name.isNotBlank()) name else "Guest"
        binding.tvUserEmail.text = email
    }

    private fun setupListeners() {
        binding.layoutAccount.setOnClickListener {
            Toast.makeText(requireContext(), "Account settings coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.layoutSecurity.setOnClickListener {
            Toast.makeText(requireContext(), "Security settings coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.layoutDownloadBookings.setOnClickListener {
            findNavController().navigate(R.id.action_account_to_past_bookings)
        }

        binding.tvLogout.setOnClickListener {
            viewModel.logout(requireActivity().application)
            findNavController().navigate(R.id.action_account_to_login)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
