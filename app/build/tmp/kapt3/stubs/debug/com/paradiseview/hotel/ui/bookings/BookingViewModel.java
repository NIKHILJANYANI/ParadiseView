package com.paradiseview.hotel.ui.bookings;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0014J\u000e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0012R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/paradiseview/hotel/ui/bookings/BookingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "bookings", "Landroidx/lifecycle/LiveData;", "", "Lcom/paradiseview/hotel/data/model/Booking;", "getBookings", "()Landroidx/lifecycle/LiveData;", "paidBookings", "getPaidBookings", "pendingBookings", "getPendingBookings", "repository", "Lcom/paradiseview/hotel/data/repository/BookingRepository;", "userId", "", "addBooking", "", "hotel", "Lcom/paradiseview/hotel/data/model/Hotel;", "checkIn", "checkOut", "payForAllPending", "payForBooking", "bookingId", "app_debug"})
public final class BookingViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.paradiseview.hotel.data.repository.BookingRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String userId = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.paradiseview.hotel.data.model.Booking>> bookings = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.paradiseview.hotel.data.model.Booking>> pendingBookings = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.paradiseview.hotel.data.model.Booking>> paidBookings = null;
    
    public BookingViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.paradiseview.hotel.data.model.Booking>> getBookings() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.paradiseview.hotel.data.model.Booking>> getPendingBookings() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.paradiseview.hotel.data.model.Booking>> getPaidBookings() {
        return null;
    }
    
    public final void addBooking(@org.jetbrains.annotations.NotNull()
    com.paradiseview.hotel.data.model.Hotel hotel, @org.jetbrains.annotations.NotNull()
    java.lang.String checkIn, @org.jetbrains.annotations.NotNull()
    java.lang.String checkOut) {
    }
    
    public final void payForBooking(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId) {
    }
    
    public final void payForAllPending() {
    }
}