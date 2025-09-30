package com.reservation.repository;

import com.reservation.model.HallReservation;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HallRepository extends MongoRepository<HallReservation, String> {

	   HallReservation findByHallNo(int hallNo);
	    
	   HallReservation deleteByHallNo(int hallNo);
	}
