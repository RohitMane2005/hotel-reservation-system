package com.rohitmane.hotel;

import java.util.*;

/**
 * Core business logic for managing hotel rooms, reservations, and cancellations.
 */
public class HotelService {
    private final List<Room> rooms = new ArrayList<>();
    private final List<Reservation> reservations;
    private final PaymentService paymentService = new PaymentService();
    private final FileStorage storage = new FileStorage();

    public HotelService() {
        initializeRooms();
        this.reservations = storage.loadReservations();
        syncRoomAvailability();
    }

    private void initializeRooms() {
        rooms.add(new Room(101, RoomCategory.STANDARD, 80.0));
        rooms.add(new Room(102, RoomCategory.STANDARD, 80.0));
        rooms.add(new Room(201, RoomCategory.DELUXE, 140.0));
        rooms.add(new Room(202, RoomCategory.DELUXE, 140.0));
        rooms.add(new Room(301, RoomCategory.SUITE, 250.0));
        rooms.add(new Room(302, RoomCategory.SUITE, 250.0));
    }

    private void syncRoomAvailability() {
        for (Reservation r : reservations) {
            if (!r.isCancelled()) {
                Room room = findRoomByNumber(r.getRoomNumber());
                if (room != null) {
                    room.setAvailable(false);
                }
            }
        }
    }

    public List<Room> getAllRooms() {
        return rooms;
    }

    public List<Room> searchAvailableRooms(RoomCategory category) {
        List<Room> result = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable() && (category == null || room.getCategory() == category)) {
                result.add(room);
            }
        }
        return result;
    }

    public Room findRoomByNumber(int roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    public Reservation bookRoom(String guestName, int roomNumber, int nights, String paymentMethod) {
        Room room = findRoomByNumber(roomNumber);
        if (room == null || !room.isAvailable() || nights <= 0) {
            return null;
        }
        double total = room.getPricePerNight() * nights;
        if (!paymentService.processPayment(paymentMethod, total)) {
            return null;
        }

        String id = "RES-" + (1000 + reservations.size() + 1);
        Reservation reservation = new Reservation(id, guestName, roomNumber, room.getCategory(), nights, total, paymentMethod);
        reservations.add(reservation);
        room.setAvailable(false);
        storage.saveReservations(reservations);
        return reservation;
    }

    public boolean cancelReservation(String reservationId) {
        for (Reservation r : reservations) {
            if (r.getReservationId().equalsIgnoreCase(reservationId) && !r.isCancelled()) {
                r.setCancelled(true);
                Room room = findRoomByNumber(r.getRoomNumber());
                if (room != null) {
                    room.setAvailable(true);
                }
                storage.saveReservations(reservations);
                return true;
            }
        }
        return false;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }
}
