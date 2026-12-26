package com.rohitmane.hotel;

/**
 * Represents a guest's hotel reservation.
 */
public class Reservation {
    private final String reservationId;
    private final String guestName;
    private final int roomNumber;
    private final RoomCategory category;
    private final int nights;
    private final double totalAmount;
    private final String paymentMethod;
    private boolean cancelled;

    public Reservation(String reservationId, String guestName, int roomNumber,
                       RoomCategory category, int nights, double totalAmount, String paymentMethod) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.nights = nights;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.cancelled = false;
    }

    public String getReservationId() { return reservationId; }
    public String getGuestName() { return guestName; }
    public int getRoomNumber() { return roomNumber; }
    public RoomCategory getCategory() { return category; }
    public int getNights() { return nights; }
    public double getTotalAmount() { return totalAmount; }
    public String getPaymentMethod() { return paymentMethod; }
    public boolean isCancelled() { return cancelled; }
    public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }

    public String toCsvLine() {
        return String.join(",",
                reservationId,
                guestName.replace(",", " "),
                String.valueOf(roomNumber),
                category.name(),
                String.valueOf(nights),
                String.valueOf(totalAmount),
                paymentMethod,
                String.valueOf(cancelled));
    }

    public static Reservation fromCsvLine(String line) {
        String[] parts = line.split(",");
        if (parts.length < 8) return null;
        Reservation r = new Reservation(
                parts[0],
                parts[1],
                Integer.parseInt(parts[2]),
                RoomCategory.valueOf(parts[3]),
                Integer.parseInt(parts[4]),
                Double.parseDouble(parts[5]),
                parts[6]
        );
        r.setCancelled(Boolean.parseBoolean(parts[7]));
        return r;
    }

    @Override
    public String toString() {
        return String.format("[%s] Guest: %-15s | Room: %d (%s) | %d night(s) | Total: $%.2f | Paid via: %s | Status: %s",
                reservationId, guestName, roomNumber, category, nights, totalAmount,
                paymentMethod, cancelled ? "CANCELLED" : "CONFIRMED");
    }
}
