package com.reservation.service;

import java.util.List;

import com.reservation.model.Room;
import com.reservation.model.RoomReservation;
import com.reservation.repository.RoomRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;

@Service
public class RoomService {
	
	 @Autowired
    private RoomRepository roomRepository;
	 
	    @Autowired
	   	RestTemplate restTemplate;
   

    public RoomReservation saveReservation(RoomReservation reservation) {
        return roomRepository.save(reservation);
    }

    public RoomReservation findReservationByRoomNo(int roomNo) {
        return roomRepository.findByRoomNo(roomNo);
    }
    
    public RoomReservation updateRoom(int roomNo, RoomReservation reservation) {
		RoomReservation r=roomRepository.findByRoomNo(roomNo);
		
		r.setRoomNo(reservation.getRoomNo());
		r.setUserName(reservation.getUserName());
		r.setroomType(reservation.getroomType());
		r.setMobileNo(reservation.getMobileNo());
		r.setCheckinDate(reservation.getCheckinDate());
		r.setCheckoutDate(reservation.getCheckoutDate());
		
		
		roomRepository.save(r);

		return r;
	}
    
    public void deleteRerservation(int roomNo) {
         roomRepository.deleteByRoomNo(roomNo);
    }

	public List<RoomReservation> findAllReservations() {
        return roomRepository.findAll();
		
	}

	
	public Room getRoomDetails(@PathVariable("roomNo") int roomNo2) {
		// String roomNo = null;
		return restTemplate.getForObject("http://roomservice/getRoom/"+roomNo2,Room.class);
		
	}

	
	
}

	


