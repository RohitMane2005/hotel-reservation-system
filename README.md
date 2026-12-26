# Hotel Reservation System (Java)

An Object-Oriented Java Hotel Reservation System supporting room categorization (`STANDARD`, `DELUXE`, `SUITE`), searching available rooms, making and cancelling reservations, payment simulation, and **File I/O persistence**.

## Project Structure
```text
hotel-reservation-system/
├── README.md
└── src/
    └── com/
        └── rohitmane/
            └── hotel/
                ├── Main.java               # Console UI entry point
                ├── RoomCategory.java       # Enum for room categories (Standard, Deluxe, Suite)
                ├── Room.java               # Room entity model
                ├── Reservation.java        # Reservation model with cost & payment status
                ├── PaymentService.java     # Simulated payment processing (Card / UPI / Cash)
                ├── FileStorage.java        # File I/O persistence for bookings
                └── HotelService.java       # Core business logic (search, book, cancel, view)
```

## Features
- **Room Categorization:** Standard, Deluxe, and Suite rooms with nightly pricing.
- **Search & Availability:** Filter available rooms by category or view all rooms.
- **Reservation Management:** Book rooms with guest details, view booking details, and cancel reservations (restoring availability).
- **Payment Simulation:** Simulates payment verification for Card, UPI, or Cash.
- **Persistence:** Saves and loads reservations automatically to `reservations.csv`.

## How to Compile & Run
```bash
javac -d out src/com/rohitmane/hotel/*.java
java -cp out com.rohitmane.hotel.Main
```
