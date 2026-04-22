# Add project to Android Studio
# 1. Open Android Studio → File → Open → select this folder
# 2. Click "Trust Project"
# 3. Wait for Gradle sync to complete
# 4. Run the app on emulator or device

## Project Structure
- Package: com.paradiseview.hotel
- Min SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Architecture: MVVM + Room + Navigation

## Features
- Splash screen with auto-login
- Login & Sign Up with local Room DB authentication
- Home with hotel cards, category filters, hero banner
- Rooms grid with search
- Room detail with amenities & gallery
- Payment (card + UPI)
- Bookings management
- Account with profile
- QR code generation for booking download
- PDF generation to Downloads folder

## Key Dependencies
- Navigation Component 2.7.4
- Room 2.6.0
- ZXing Core 3.5.2 (QR code)
- CircleImageView 3.1.0
- Material Components 1.10.0
