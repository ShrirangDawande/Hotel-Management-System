package io.microservices.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.microservices.models.Room;
import io.microservices.repository.RoomRepo;

@Service
public class RoomService {

	@Autowired
	RoomRepo roomRepo;

	public Room addRoom(Room room) {
		return roomRepo.save(room);
	}

	public List<Room> getAllRoom() {
		return roomRepo.findAll();
	}

	public Room getRoomByRoomNo(int roomNo) {
		return roomRepo.findByRoomNo(roomNo);
	}
	
	public Room updateRoom(int roomNo, Room room) {
		Room r=roomRepo.findByRoomNo(roomNo);
		
		r.setRoomNo(room.getRoomNo());
		r.setRoomType(room.getRoomType());
	    r.setRoomCharge(room.getRoomCharge());
	    r.setAvailability(room.getAvailability());
	    r.setRoomServices(room.getRoomServices());
	 
		roomRepo.save(r);
		return r;
	}

	public void deleteRoom(int roomNo) {
		 roomRepo.deleteByRoomNo(roomNo);
	}
	
//	public List<Room> getAllRoomNo(){
//		  List<Room>l1=new ArrayList<>();
//		  Room r=new Room();
//		  for(int i=1;i<getAllRoom().size();i++) {
//		 
//		  Room r1=roomRepo.findByRoomNo(i); 
//		   //r.setRoomNo(r1.getRoomNo());
//		    r.setRoomNo(r1.getRoomNo());
//		    l1.add(r);
//		    }
//		 
//		return l1;

}
	
	
	//store variable 
	
