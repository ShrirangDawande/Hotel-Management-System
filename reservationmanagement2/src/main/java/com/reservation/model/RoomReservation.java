package com.reservation.model;

import java.util.Date;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Room Reservation")
public class RoomReservation {
    
	@Id
	private ObjectId _id;
	private int roomNo;
	private String userName;
	private String roomType;                         // type of booking like AC,non-AC,Exotic
    private long mobileNo;
	private Date checkinDate;
    private Date checkoutDate;
	
	public long getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(long mobileNo) {
		this.mobileNo = mobileNo;
	}
    public Date getCheckinDate() {
		return checkinDate;
	}
	public void setCheckinDate(Date checkinDate) {
		this.checkinDate = checkinDate;
	}
	public Date getCheckoutDate() {
		return checkoutDate;
	}
	public void setCheckoutDate(Date checkoutDate) {
		this.checkoutDate = checkoutDate;
	}
	public int getRoomNo() {
		return roomNo;
	}
	public void setRoomNo(int roomNo) {
		this.roomNo = roomNo;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getroomType() {
		return roomType;
	}
	public void setroomType(String roomType) {
		this.roomType = roomType;
	}
	public RoomReservation() {
		
	}
	
	public RoomReservation(int roomNo, String userName,long mobileNo, String roomType, Date checkinDate,
			Date checkoutDate) {
		super();
		this.roomNo = roomNo;
		this.userName = userName;
		this.roomType = roomType;
		this.mobileNo=mobileNo;
		this.checkinDate = checkinDate;
		this.checkoutDate = checkoutDate;
	}
}