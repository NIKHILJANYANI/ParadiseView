package com.paradiseview.hotel.ui.account

import android.graphics.Bitmap
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.paradiseview.hotel.databinding.FragmentDownloadBookingBinding
import com.paradiseview.hotel.utils.PdfGenerator
import com.paradiseview.hotel.utils.QRCodeGenerator
import com.paradiseview.hotel.utils.SharedPreferencesHelper
import java.util.UUID

class DownloadBookingFragment : Fragment() {

    private var _binding: FragmentDownloadBookingBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AccountViewModel by viewModels()
    private var qrBitmap: Bitmap? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDownloadBookingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        generateQRCode()
        setupListeners()
    }

    private fun generateQRCode() {
        val bookingId = "PV-${UUID.randomUUID().toString().take(8).uppercase()}"
        val userName = SharedPreferencesHelper.getCurrentUserName(requireContext())
        val content = QRCodeGenerator.buildBookingContent(
            bookingId = bookingId,
            hotelName = "Paradise View Hotel",
            checkIn = "27 May 2025",
            checkOut = "28 May 2025",
            price = 19000
        )
        qrBitmap = QRCodeGenerator.generateQRCode(content, 600)
        binding.imgQrCode.setImageBitmap(qrBitmap)
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener { findNavController().navigateUp() }

        binding.btnDownloadPdf.setOnClickListener {
            val userName = SharedPreferencesHelper.getCurrentUserName(requireContext())
            val bookingId = "PV-${UUID.randomUUID().toString().take(8).uppercase()}"
            PdfGenerator.generateBookingPdf(
                context = requireContext(),
                bookingId = bookingId,
                hotelName = "The Royal Room",
                guestName = userName.ifBlank { "Guest" },
                checkIn = "27 May 2025",
                checkOut = "28 May 2025",
                price = 19000
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
