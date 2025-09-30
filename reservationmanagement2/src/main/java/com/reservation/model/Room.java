package com.reservation.model;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Rooms")
public class Room {
                      // id=roomNo
	private int roomNo;
	private String roomType;
	private int roomCharge;                               // it is roomcharges per date
	private boolean availability;
	private String roomServices ; 
	
	public int getRoomNo() {
		return roomNo;
	}
	public void setRoomNo(int roomNo) {
		this.roomNo = roomNo;
	}
	public String getRoomType() {
		return roomType;
	}
	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}
	public int getRoomCharge() {
		return roomCharge;
	}
	public void setRoomCharge(int roomCharge) {
		this.roomCharge = roomCharge;
	}
    
	public boolean isAvailability() {
		return availability;
	}
	public void setAvailability(boolean availability) {
		this.availability = availability;
	}
	public String getRoomServices() {
		return roomServices;
	}
	public void setRoomServices(String roomServices) {
		this.roomServices = roomServices;
	}
	public Room() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Room(int roomNo, String roomType, int roomCharge, boolean availability, String roomServices) {
		super();
		this.roomNo = roomNo;
		this.roomType = roomType;
		this.roomCharge = roomCharge;
		this.availability = availability;
		this.roomServices = roomServices;
	}
	
}
