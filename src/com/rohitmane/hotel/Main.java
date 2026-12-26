package com.rohitmane.hotel;

import java.util.List;
import java.util.Scanner;

/**
 * Console-based entry point for the Hotel Reservation System.
 */
public class Main {
    private static final HotelService hotelService = new HotelService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("=== Hotel Reservation System ===");

        while (running) {
            System.out.println("\n1. View All Rooms");
            System.out.println("2. Search Available Rooms by Category");
            System.out.println("3. Book a Room");
            System.out.println("4. Cancel a Reservation");
            System.out.println("5. View All Reservations");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Invalid input. Enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1 -> displayRooms(hotelService.getAllRooms());
                case 2 -> handleSearch();
                case 3 -> handleBooking();
                case 4 -> handleCancellation();
                case 5 -> displayReservations();
                case 6 -> {
                    running = false;
                    System.out.println("Thank you for using Hotel Reservation System!");
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void displayRooms(List<Room> rooms) {
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
            return;
        }
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    private static void handleSearch() {
        System.out.print("Enter category (STANDARD / DELUXE / SUITE or ALL): ");
        String input = scanner.nextLine().trim().toUpperCase();
        RoomCategory category = null;
        if (!input.equals("ALL")) {
            try {
                category = RoomCategory.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid category.");
                return;
            }
        }
        displayRooms(hotelService.searchAvailableRooms(category));
    }

    private static void handleBooking() {
        displayRooms(hotelService.searchAvailableRooms(null));
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter room number: ");
        int roomNumber = scanner.nextInt();
        System.out.print("Enter number of nights: ");
        int nights = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter payment method (CARD / UPI / CASH): ");
        String method = scanner.nextLine().trim().toUpperCase();

        Reservation res = hotelService.bookRoom(name, roomNumber, nights, method);
        if (res != null) {
            System.out.println("Booking confirmed!\n" + res);
        } else {
            System.out.println("Booking failed. Room may be unavailable or details invalid.");
        }
    }

    private static void handleCancellation() {
        displayReservations();
        System.out.print("Enter Reservation ID to cancel: ");
        String id = scanner.nextLine().trim();
        if (hotelService.cancelReservation(id)) {
            System.out.println("Reservation " + id + " cancelled successfully.");
        } else {
            System.out.println("Reservation not found or already cancelled.");
        }
    }

    private static void displayReservations() {
        List<Reservation> list = hotelService.getReservations();
        if (list.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        for (Reservation r : list) {
            System.out.println(r);
        }
    }
}
