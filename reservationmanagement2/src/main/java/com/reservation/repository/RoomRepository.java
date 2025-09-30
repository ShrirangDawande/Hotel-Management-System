package com.reservation.repository;

import com.reservation.model.RoomReservation;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends MongoRepository<RoomReservation, String> {

    RoomReservation findByRoomNo(int roomNo);
    
    RoomReservation deleteByRoomNo(int roomNo);

//	RoomReservation findById(int id);
//	
//	RoomReservation deleteById(int roomNo);
}