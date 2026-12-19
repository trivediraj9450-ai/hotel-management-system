package model;

import java.time.LocalDate;

public class Booking {

    private int bookingId;
    private int roomNo;
    private int guestId;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Booking(int roomNo, int guestId, LocalDate checkIn, LocalDate checkOut) {
        this.roomNo = roomNo;
        this.guestId = guestId;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public int getBookingId() { return bookingId; }
    public int getRoomNo() { return roomNo; }
    public int getGuestId() { return guestId; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
}