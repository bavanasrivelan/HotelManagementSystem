package com.wipro.hms.service;

import java.util.ArrayList;

import com.wipro.hms.entity.Booking;
import com.wipro.hms.entity.Guest;
import com.wipro.hms.entity.Room;
import com.wipro.hms.util.BookingException;
import com.wipro.hms.util.InvalidGuestException;
import com.wipro.hms.util.RoomNotAvailableException;

public class HotelService {

    private ArrayList<Guest> guestList;
    private ArrayList<Room> roomList;
    private ArrayList<Booking> bookingList;

    public HotelService(ArrayList<Guest> guestList, ArrayList<Room> roomList, ArrayList<Booking> bookingList) {
        this.guestList = guestList;
        this.roomList = roomList;
        this.bookingList = bookingList;
    }

    public boolean validateGuest(String guestId) throws InvalidGuestException {
        for (Guest g : guestList) {
            if (g.getGuestId().equals(guestId)) {
                return true;
            }
        }
        throw new InvalidGuestException();
    }

    public boolean checkRoomAvailability(String roomId) throws RoomNotAvailableException {
        for (Room r : roomList) {
            if (r.getRoomId().equals(roomId)) {
                if (r.getIsAvailable()) {
                    return true;
                } else {
                    throw new RoomNotAvailableException();
                }
            }
        }
        throw new RoomNotAvailableException();
    }

    public Booking bookRoom(String guestId, String roomId, int nights) throws Exception {
        validateGuest(guestId);
        checkRoomAvailability(roomId);
        Room room = null;
        for (Room r : roomList) {
            if (r.getRoomId().equals(roomId)) {
                room = r;
                break;
            }
        }
        String bookingId = "B" + (bookingList.size() + 1);
        double totalAmount = room.getPricePerNight() * nights;
        Booking booking = new Booking(bookingId, guestId, roomId, nights, totalAmount);
        bookingList.add(booking);
        room.setIsAvailable(false);
        return booking;
    }

    public boolean checkout(String bookingId) throws BookingException {
        Booking booking = null;
        for (Booking b : bookingList) {
            if (b.getBookingId().equals(bookingId)) {
                booking = b;
                break;
            }
        }
        if (booking == null) {
            throw new BookingException();
        }
        for (Room r : roomList) {
            if (r.getRoomId().equals(booking.getRoomId())) {
                r.setIsAvailable(true);
                break;
            }
        }
        return true;
    }

    public void printGuestBookings(String guestId) {
        boolean found = false;
        for (Booking b : bookingList) {
            if (b.getGuestId().equals(guestId)) {
                found = true;
                System.out.println("Booking ID : " + b.getBookingId());
                System.out.println("Guest ID : " + b.getGuestId());
                System.out.println("Room ID : " + b.getRoomId());
                System.out.println("Number of Nights : " + b.getNumberOfNights());
                System.out.println("Total Amount : Rs." + b.getTotalAmount());
                System.out.println();
            }
        }
        if (!found) {
            System.out.println("No bookings found.");         
        }
    }
}