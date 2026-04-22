package com.paradiseview.hotel.utils

import com.paradiseview.hotel.data.model.Booking
import com.paradiseview.hotel.data.model.Hotel
import java.util.UUID

object MockDataProvider {

    fun getHotels(): List<Hotel> = listOf(
        Hotel(
            id = "hotel_001",
            name = "The Royal Hotel",
            location = "Mumbai, India",
            pricePerNight = 19000,
            rating = 4.5f,
            category = "The Royal",
            imageResName = "img_room_royal",
            isAvailable = true,
            amenities = "42\" Television,Bath tube,326 double wall,Free breakfast",
            description = "The elegant luxury bedrooms in this gallery showcase custom interior designs & decorating ideas. View pictures and find your perfect luxury bedroom design. Experience the finest hospitality at The Royal Hotel.",
            galleryImages = "img_gallery_bath,img_gallery_living,img_gallery_view",
            checkInTime = "2:00 PM",
            checkOutTime = "11:00 AM"
        ),
        Hotel(
            id = "hotel_002",
            name = "The Venice",
            location = "Mumbai, India",
            pricePerNight = 17000,
            rating = 4.0f,
            category = "Standard",
            imageResName = "img_hotel_venice",
            isAvailable = true,
            amenities = "42\" Television,Free breakfast,326 double wall,Bath tube",
            description = "Inspired by the timeless beauty of Venice, this hotel offers a unique blend of Italian architecture and modern luxury. Enjoy an unforgettable stay by the waterfront.",
            galleryImages = "img_gallery_living,img_gallery_bath,img_gallery_view",
            checkInTime = "3:00 PM",
            checkOutTime = "12:00 PM"
        ),
        Hotel(
            id = "hotel_003",
            name = "Standard Room",
            location = "Mumbai, India",
            pricePerNight = 12000,
            rating = 4.5f,
            category = "Standard",
            imageResName = "img_room_standard",
            isAvailable = true,
            amenities = "42\" Television,Free breakfast,326 double wall,Bath tube",
            description = "Our Standard Rooms offer a comfortable and cozy retreat with all the essential amenities. Perfect for business travelers and weekend getaways, these well-appointed rooms deliver exceptional value.",
            galleryImages = "img_gallery_bath,img_gallery_view,img_gallery_living",
            checkInTime = "2:00 PM",
            checkOutTime = "11:00 AM"
        ),
        Hotel(
            id = "hotel_004",
            name = "Executive Room",
            location = "Mumbai, India",
            pricePerNight = 31000,
            rating = 4.0f,
            category = "Executive",
            imageResName = "img_room_executive",
            isAvailable = true,
            amenities = "42\" Television,Bath tube,Free breakfast,326 double wall",
            description = "Designed for the discerning executive, these rooms combine a professional workspace with premium comfort. Enjoy high-speed WiFi, a dedicated work desk, and access to the executive lounge.",
            galleryImages = "img_gallery_view,img_gallery_bath,img_gallery_living",
            checkInTime = "2:00 PM",
            checkOutTime = "12:00 PM"
        ),
        Hotel(
            id = "hotel_005",
            name = "Deluxe Room",
            location = "Mumbai, India",
            pricePerNight = 28000,
            rating = 4.5f,
            category = "Deluxe suite",
            imageResName = "img_room_deluxe",
            isAvailable = true,
            amenities = "42\" Television,Bath tube,Free breakfast,326 double wall",
            description = "The Deluxe Rooms offer an elevated level of luxury with premium furnishings, a plush king-size bed, and a stunning view of the city skyline. Every detail is crafted for your comfort.",
            galleryImages = "img_gallery_living,img_gallery_view,img_gallery_bath",
            checkInTime = "2:00 PM",
            checkOutTime = "11:00 AM"
        ),
        Hotel(
            id = "hotel_006",
            name = "Suite",
            location = "Mumbai, India",
            pricePerNight = 39000,
            rating = 4.0f,
            category = "King's suite",
            imageResName = "img_room_suite",
            isAvailable = true,
            amenities = "42\" Television,Bath tube,Free breakfast,326 double wall",
            description = "Our Suites represent the pinnacle of luxury accommodation. With a separate living area, a private dining space, and panoramic views of the Arabian Sea, this is the ultimate indulgence.",
            galleryImages = "img_gallery_bath,img_gallery_living,img_gallery_view",
            checkInTime = "3:00 PM",
            checkOutTime = "12:00 PM"
        ),
        Hotel(
            id = "hotel_007",
            name = "King's Manor",
            location = "Mumbai, India",
            pricePerNight = 25000,
            rating = 4.5f,
            category = "King's suite",
            imageResName = "img_room_kings",
            isAvailable = true,
            amenities = "42\" Television,Bath tube,Free breakfast,326 double wall",
            description = "The King's Manor suite is a royal retreat offering the grandeur and elegance of a royal residence. Experience regal opulence with a four-poster canopy bed and butler service.",
            galleryImages = "img_gallery_view,img_gallery_living,img_gallery_bath",
            checkInTime = "2:00 PM",
            checkOutTime = "11:00 AM"
        )
    )

    fun getSampleBookings(): List<Booking> = listOf(
        Booking(
            id = "booking_demo_001",
            userId = "demo_user",
            hotelId = "hotel_001",
            hotelName = "The Royal Room",
            hotelImageResName = "img_room_royal",
            pricePerNight = 19000,
            rating = 4.5f,
            checkIn = "27 May 2025",
            checkOut = "28 May 2025",
            isPaid = false
        ),
        Booking(
            id = "booking_demo_002",
            userId = "demo_user",
            hotelId = "hotel_003",
            hotelName = "Standard Room",
            hotelImageResName = "img_room_standard",
            pricePerNight = 12000,
            rating = 4.5f,
            checkIn = "10 Jun 2025",
            checkOut = "12 Jun 2025",
            isPaid = false
        ),
        Booking(
            id = "booking_demo_003",
            userId = "demo_user",
            hotelId = "hotel_004",
            hotelName = "Executive Room",
            hotelImageResName = "img_room_executive",
            pricePerNight = 31000,
            rating = 4.0f,
            checkIn = "15 Jun 2025",
            checkOut = "17 Jun 2025",
            isPaid = false
        ),
        Booking(
            id = "booking_demo_004",
            userId = "demo_user",
            hotelId = "hotel_005",
            hotelName = "Deluxe Room",
            hotelImageResName = "img_room_deluxe",
            pricePerNight = 28000,
            rating = 4.5f,
            checkIn = "20 Jun 2025",
            checkOut = "22 Jun 2025",
            isPaid = false
        ),
        Booking(
            id = "booking_demo_005",
            userId = "demo_user",
            hotelId = "hotel_006",
            hotelName = "Suite",
            hotelImageResName = "img_room_suite",
            pricePerNight = 39000,
            rating = 4.0f,
            checkIn = "1 Jul 2025",
            checkOut = "3 Jul 2025",
            isPaid = false
        )
    )

    val categories = listOf(
        "All",
        "The Royal",
        "Standard",
        "Executive",
        "King's suite",
        "Deluxe suite"
    )
}
