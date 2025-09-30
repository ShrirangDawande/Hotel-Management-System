package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.guest.models.Guest;
import com.example.guest.repository.GuestRepository;


@Service
public class GuestService {

	@Autowired
	GuestRepository guestRepository;
	
	public List<Guest> fetchAllGuests() {
		return guestRepository.findAll();
	}
	
	public Optional<Guest> getById(long id) {
		return guestRepository.findById(id);
	}
	
	public Guest saveGuest(Guest guest) {
		return guestRepository.save(guest);
	}
	
	public void deleteGuest(Guest guest) {
		 guestRepository.delete(guest);
	}
}
