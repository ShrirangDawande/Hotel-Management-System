package io.microservices.controller;

import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import io.microservices.models.Room;
import io.microservices.services.RoomService;

@RestController
@RequestMapping("/roomservice/")
public class RoomController {
	
	@Autowired 
	RoomService roomService;
	
	private static final org.slf4j.Logger logger = LoggerFactory.getLogger(RoomController.class);
	
	@PostMapping("/postRoom")
	public ResponseEntity<Room>  addRooms(@RequestBody Room room) {
		logger.error("addRoom() method executed");
    try {
    	roomService.addRoom(room);
        return ResponseEntity.ok(room); 
    }
    catch(Exception e) {
    	e.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
}
    
    @GetMapping("/getRoom/{roomNo}")
    public Room viewRoomByRoomNo(@PathVariable("roomNo") int roomNo) {
		logger.error("viewRoomBy() method executed");
    return roomService.getRoomByRoomNo(roomNo);    		
}
  
    @GetMapping("/getAllRooms")
    public List<Room> viewAllRooms() {
		logger.error("viewAllRooms() method executed");
	    return roomService.getAllRoom(); 
	}
    
    @PutMapping("/updateRoom/{roomNo}")
    public Room updateRoom(@PathVariable("roomNo") int roomNo,@RequestBody Room room) {
		logger.error("updateRoom() method executed");
    return roomService.updateRoom(roomNo, room);
    	
    }
    
    @DeleteMapping("/deleteRoom/{roomNo}")
    public void deleteRoom(@PathVariable("roomNo") int roomNo) {
		logger.error("deleteRoom() method executed");
		roomService.deleteRoom(roomNo);
	   }
    
    @GetMapping("/noOfRooms")
    	public int getNoOfRooms() {
		List<Room>noofrooms=roomService.getAllRoom();
		int len=noofrooms.size();
        return len;
    }
   
}