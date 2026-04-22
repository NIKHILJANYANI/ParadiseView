package com.paradiseview.hotel.ui.rooms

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
import com.paradiseview.hotel.databinding.FragmentRoomsBinding
import com.paradiseview.hotel.ui.adapter.CategoryChipAdapter
import com.paradiseview.hotel.ui.adapter.HotelAdapter
import com.paradiseview.hotel.ui.home.HotelViewModel
import com.paradiseview.hotel.utils.MockDataProvider

class RoomsFragment : Fragment() {

    private var _binding: FragmentRoomsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HotelViewModel by activityViewModels()
    private lateinit var roomAdapter: HotelAdapter
    private lateinit var categoryAdapter: CategoryChipAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRoomsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapters()
        observeViewModel()
        setupSearch()
    }

    private fun setupAdapters() {
        roomAdapter = HotelAdapter(
            onHotelClick = { hotel -> navigateToDetail(hotel) }
        )
        binding.rvRooms.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = roomAdapter
        }

        categoryAdapter = CategoryChipAdapter(MockDataProvider.categories) { category ->
            viewModel.selectCategory(category)
        }
        binding.rvRoomCategories.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = categoryAdapter
        }
    }

    private fun observeViewModel() {
        viewModel.hotels.observe(viewLifecycleOwner) { rooms ->
            roomAdapter.submitList(rooms)
        }
    }

    private fun setupSearch() {
        binding.etSearchRoom.addTextChangedListener(object : TextWatcher {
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
        findNavController().navigate(R.id.action_rooms_to_room_detail, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
