package com.paradiseview.hotel.ui.home

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.paradiseview.hotel.R
import com.paradiseview.hotel.data.model.Hotel
import com.paradiseview.hotel.databinding.FragmentHomeBinding
import com.paradiseview.hotel.ui.adapter.CategoryChipAdapter
import com.paradiseview.hotel.ui.adapter.HotelAdapter
import com.paradiseview.hotel.utils.MockDataProvider

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HotelViewModel by activityViewModels()
    private lateinit var hotelAdapter: HotelAdapter
    private lateinit var categoryAdapter: CategoryChipAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapters()
        observeViewModel()
        setupListeners()
    }

    private fun setupAdapters() {
        // Hotel grid adapter
        hotelAdapter = HotelAdapter(
            onHotelClick = { hotel -> navigateToDetail(hotel) },
            onFavoriteClick = { /* toggle favorite */ }
        )
        binding.rvHotels.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = hotelAdapter
            isNestedScrollingEnabled = false
        }

        // Category chips
        categoryAdapter = CategoryChipAdapter(MockDataProvider.categories) { category ->
            viewModel.selectCategory(category)
        }
        binding.rvCategories.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = categoryAdapter
        }
    }

    private fun observeViewModel() {
        viewModel.hotels.observe(viewLifecycleOwner) { hotels ->
            hotelAdapter.submitList(hotels)
            binding.tvHotelCount.text = "${hotels.size} hotels found"
        }
    }

    private fun setupListeners() {
        binding.btnBookNow.setOnClickListener {
            findNavController().navigate(R.id.roomsFragment)
        }

        binding.tvViewAll.setOnClickListener {
            findNavController().navigate(R.id.roomsFragment)
        }

        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                viewModel.search(s.toString())
            }
        })
    }

    private fun navigateToDetail(hotel: Hotel) {
        viewModel.selectHotel(hotel)
        val bundle = Bundle().apply { putString("hotelId", hotel.id) }
        findNavController().navigate(R.id.action_home_to_room_detail, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
