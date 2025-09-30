package com.reservation.model;

import java.util.Date;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Hall Reservation")
public class HallReservation {
    
	@Id
	private ObjectId _id;
	private int hallNo;
	private String userName;
	private String hallType;                                  // type of booking like AC,non-AC,Exotic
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
	public int getHallNo() {
		return hallNo;
	}
	public void setHallNo(int hallNo) {
		this.hallNo = hallNo;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	public String getHallType() {
		return hallType;
	}
	public void setHallType(String hallType) {
		this.hallType = hallType;
	}
	public HallReservation() {
		
	}
	
	public HallReservation(int hallNo, String userName,long mobileNo,String hallType, Date checkinDate,
			Date checkoutDate) {
		super();
		this.hallNo = hallNo;
		this.userName = userName;
		this.hallType = hallType;
		this.mobileNo=mobileNo;
		this.checkinDate = checkinDate;
		this.checkoutDate = checkoutDate;
	}
}