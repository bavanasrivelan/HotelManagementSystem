package com.wipro.hms.entity;

public class Booking {
     private String bookingId;
     private String guestId;
     private String roomId;
     private int numberOfNights;
     private double totalAmount;

     public Booking(String bookingId, String guestId, String roomId, int numberOfNights, double totalAmount) {
         this.bookingId = bookingId;
         this.guestId = guestId;
         this.roomId = roomId;
         this.numberOfNights = numberOfNights;
         this.totalAmount = totalAmount;
     }
     
     public void setBookingId(String bookingId) {
    	 this.bookingId=bookingId;
     }
     public String getBookingId() {
    	 return bookingId;
     }
     public void setGuestId(String guestId) {
  	   this.guestId=guestId;
     }
     public String getGuestId() {
  	   return guestId;
     }
     public void setRoomId(String roomId) {
 		this.roomId=roomId;
 	}
 	public String getRoomId() {
 		return roomId;
 	}
 	public void setNumberOfNights(int numberOfNights) {
 		this.numberOfNights=numberOfNights;
 	}
 	public int getNumberOfNights() {
 		return numberOfNights;
 	}
 	public void setTotalAmount(double totalAmount) {
 		this.totalAmount=totalAmount;
 	}
 	public double getTotalAmount() {
 		return totalAmount;
 	}
}
