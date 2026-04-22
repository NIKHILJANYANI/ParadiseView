package com.paradiseview.hotel.ui.payment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.paradiseview.hotel.R
import com.paradiseview.hotel.databinding.FragmentPaymentBinding
import com.paradiseview.hotel.ui.bookings.BookingViewModel

class PaymentFragment : Fragment() {

    private var _binding: FragmentPaymentBinding? = null
    private val binding get() = _binding!!
    private val bookingViewModel: BookingViewModel by viewModels()
    private var isCardExpanded = true
    private var isUpiExpanded = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPaymentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupToggleSections()
        setupListeners()
    }

    private fun setupToggleSections() {
        // Card section expanded by default
        binding.layoutCardContent.visibility = View.VISIBLE
        binding.layoutUpiContent.visibility = View.GONE

        binding.layoutCardHeader.setOnClickListener {
            isCardExpanded = !isCardExpanded
            binding.layoutCardContent.visibility = if (isCardExpanded) View.VISIBLE else View.GONE
            binding.ivCardChevron.rotation = if (isCardExpanded) 180f else 0f
        }

        binding.layoutUpiHeader.setOnClickListener {
            isUpiExpanded = !isUpiExpanded
            binding.layoutUpiContent.visibility = if (isUpiExpanded) View.VISIBLE else View.GONE
            binding.ivUpiChevron.rotation = if (isUpiExpanded) 180f else 0f
        }
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener { findNavController().navigateUp() }

        binding.btnPayNow.setOnClickListener {
            val cardNumber = binding.etCardNumber.text.toString().trim()
            val cvv = binding.etCvv.text.toString().trim()
            val validThru = binding.etValidThru.text.toString().trim()
            val name = binding.etCardName.text.toString().trim()

            if (cardNumber.isEmpty() || cvv.isEmpty() || validThru.isEmpty() || name.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all card details", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Mark all pending bookings as paid
            bookingViewModel.payForAllPending()
            Toast.makeText(requireContext(), "Payment Successful!", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.action_payment_to_download)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
