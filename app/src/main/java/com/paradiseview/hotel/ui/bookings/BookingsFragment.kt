package com.paradiseview.hotel.ui.bookings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.paradiseview.hotel.R
import com.paradiseview.hotel.databinding.FragmentBookingsBinding
import com.paradiseview.hotel.ui.adapter.BookingAdapter

class BookingsFragment : Fragment() {

    private var _binding: FragmentBookingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: BookingViewModel by viewModels()
    private lateinit var bookingAdapter: BookingAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        observeViewModel()
        setupListeners()
    }

    private fun setupRecyclerView() {
        bookingAdapter = BookingAdapter {}
        binding.rvBookings.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = bookingAdapter
        }
    }

    private fun observeViewModel() {
        viewModel.bookings.observe(viewLifecycleOwner) { bookings ->
            bookingAdapter.submitList(bookings)
            binding.tvEmptyBookings.visibility = if (bookings.isEmpty()) View.VISIBLE else View.GONE
            binding.btnPayNow.visibility = if (bookings.isNotEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun setupListeners() {
        binding.btnPayNow.setOnClickListener {
            val pendingBookings = viewModel.pendingBookings.value
            if (!pendingBookings.isNullOrEmpty()) {
                findNavController().navigate(R.id.action_bookings_to_payment)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
