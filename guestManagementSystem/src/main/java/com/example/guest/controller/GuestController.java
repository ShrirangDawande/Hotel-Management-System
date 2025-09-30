package com.example.guest.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.guest.exception.ResourceNotFoundException;
import com.example.guest.models.Guest;
import com.example.guest.repository.GuestRepository;
import com.example.service.GuestService;
import ch.qos.logback.classic.Logger;

@RestController
@RequestMapping("/api/v1/")
@CrossOrigin(origins = "http://localhost:4200")
public class GuestController {
	
	@Autowired
	private GuestRepository guestRepository;
	
    Logger logger=(Logger) LoggerFactory.getLogger(GuestController.class);
	
	@GetMapping("/guests")
	public ResponseEntity<List<Guest>> getAllGuests(){
		
        logger.error("getAllGuests() method is called succeffully");
		return ResponseEntity.ok().body(guestRepository.findAll());
	}
	
	@GetMapping("/guests/{id}")
	public ResponseEntity<Guest> getGuestsById(@PathVariable("id") Long id)
			throws ResourceNotFoundException {
		Guest guest = guestRepository.findById(id)
		.orElseThrow(() -> new ResourceNotFoundException("guest not found for this id :: " + id));
		
        logger.error("getGuestsById() method is called succeffully");
		return ResponseEntity.ok().body(guest);
	}
	
	@PostMapping("/guests")
	public Guest createGuest( @RequestBody Guest guest) {
		
        logger.error("createGuest() method is called succeffully");
		return guestRepository.save(guest);
	}
	
	
	
	@PutMapping("/guests/{id}")
	public ResponseEntity<Guest> updateGuest(@PathVariable(value = "id") Long id,
			 @RequestBody Guest guestDetails) throws ResourceNotFoundException {
		Guest guest = guestRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("guest not found for this id :: " + id));

		guest.setEmailId(guestDetails.getEmailId());
		guest.setUserName(guestDetails.getUserName());
		guest.setAddress(guestDetails.getAddress());
		guest.setCompany(guestDetails.getCompany());
		guest.setGender(guestDetails.getGender());
		guest.setPhoneNo(guestDetails.getPhoneNo());
		
		final Guest updatedGuest = guestRepository.save(guest);
		
        logger.error("updateGuest() method is called succeffully");
		return ResponseEntity.ok(updatedGuest);
	}

	@DeleteMapping("/guests/{id}")
	public Map<String, Boolean> deleteGuest(@PathVariable(value = "id") Long id)
			throws ResourceNotFoundException {
		Guest guest = guestRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("guest not found for this id :: " + id));

		guestRepository.delete(guest);
		Map<String, Boolean> response = new HashMap<>();
		response.put("deleted", Boolean.TRUE);
		
        logger.error("deleteGuest() method is called succeffully");
		return response;
	}
	
    @GetMapping("/noOfGuests")
	public int getNoOfRooms() {
	
  	List<Guest>noofguest=guestRepository.findAll();
	    int len=noofguest.size();
      return len;
}

}