package com.paradiseview.hotel.ui.account

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.paradiseview.hotel.R
import com.paradiseview.hotel.databinding.FragmentPastBookingsBinding
import com.paradiseview.hotel.ui.adapter.PastBookingAdapter

class PastBookingsFragment : Fragment() {

    private var _binding: FragmentPastBookingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AccountViewModel by viewModels()
    private lateinit var pastBookingAdapter: PastBookingAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPastBookingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
        setupListeners()
    }

    private fun setupRecyclerView() {
        pastBookingAdapter = PastBookingAdapter { selectedBookings ->
            binding.tvSelectedCount.text = "${selectedBookings.size} selected"
        }
        binding.rvPastBookings.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = pastBookingAdapter
        }
    }

    private fun observeViewModel() {
        viewModel.allBookings.observe(viewLifecycleOwner) { bookings ->
            pastBookingAdapter.submitList(bookings)
        }
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener { findNavController().navigateUp() }

        binding.btnDownloadSelected.setOnClickListener {
            val selected = pastBookingAdapter.getSelectedBookings()
            if (selected.isEmpty()) {
                Toast.makeText(requireContext(), "Please select at least one booking", Toast.LENGTH_SHORT).show()
            } else {
                findNavController().navigate(R.id.action_past_bookings_to_download)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
