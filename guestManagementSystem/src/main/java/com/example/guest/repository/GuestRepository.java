package com.example.guest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.guest.models.Guest;

@Repository
public interface GuestRepository extends CrudRepository<Guest, Long> {

	List<Guest> findAll();
	
	List<Guest> findByPhoneNo(Long phoneNo);

}
