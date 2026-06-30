package com.wipro.hms.entity;

public class Room {
	private String roomId;
	private String roomType;
	private double pricePerNight;
	private boolean isAvailable;
	
	public Room(String roomId, String roomType, double pricePerNight, boolean isAvailable) {
	        this.roomId = roomId;
	        this.roomType = roomType;
	        this.pricePerNight = pricePerNight;
	        this.isAvailable = isAvailable;
	    }
	public void setRoomId(String roomId) {
		this.roomId=roomId;
	}
	public String getRoomId() {
		return roomId;
	}
	public void setRoomType(String roomType) {
		this.roomType=roomType;
	}
	public String getRoomType() {
		return roomType;
	}
	public void setPricePerNight(double pricePerNight) {
		this.pricePerNight=pricePerNight;
	}
	public double getPricePerNight() {
		return pricePerNight;
	}
	public void setIsAvailable(boolean isAvailable) {
		this.isAvailable=isAvailable;
	}
	public boolean getIsAvailable() {
		return  isAvailable;
	}




}
