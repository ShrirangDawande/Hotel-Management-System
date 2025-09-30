package com.reservation.controller;

import java.util.Arrays;
import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reservation.model.Room;
import com.reservation.model.RoomReservation;
import com.reservation.service.RoomService;

import ch.qos.logback.classic.Logger;


@RestController
@RequestMapping("/reservation/room/")
@CrossOrigin("localhost:4200")
public class RoomController {

    @Autowired
    private RoomService roomService;
   
    Logger logger=(Logger) LoggerFactory.getLogger(RoomController.class);
    
    @PostMapping("/postReservation")
    public RoomReservation saveReservation(@RequestBody RoomReservation reservation) {

    	Logger logger=(Logger) LoggerFactory.getLogger(HallController.class);
        return roomService.saveReservation(reservation);
    }

    @GetMapping("/getReservation/id={roomNo}")
    public RoomReservation findReservationById(@PathVariable("roomNo") int roomNo) {
       
    	Logger logger=(Logger) LoggerFactory.getLogger(HallController.class);
        return roomService.findReservationByRoomNo(roomNo);
    }
    
    @GetMapping("/getAllReservation")
    public List<RoomReservation> findAllReservation() {
       
    	Logger logger=(Logger) LoggerFactory.getLogger(HallController.class);
        return roomService.findAllReservations();
    }
    
    @PutMapping("/updateReservation/id={roomNo}")
    public RoomReservation updateReservation(@PathVariable("roomNo") int roomNo,@RequestBody RoomReservation reservation) {
       
    	Logger logger=(Logger) LoggerFactory.getLogger(HallController.class);
        return roomService.updateRoom(roomNo, reservation);
    }
    
    @DeleteMapping("/deleteReservation/id={roomNo}")
    public void deleteRservationById(@PathVariable("roomNo") int roomNo){
    	
        Logger logger=(Logger) LoggerFactory.getLogger(HallController.class);
        roomService.deleteRerservation(roomNo);
    }
    
    @GetMapping("/getAllRooms/id={roomNo")
    public Room getAllRooms(@PathVariable("roomNo") int roomNo){
       
        Logger logger=(Logger) LoggerFactory.getLogger(HallController.class);
        return roomService.getRoomDetails(roomNo);
    }
      @GetMapping("/noOfRoomReservations")
	public int getNoOfRooms() {
	
    	List<RoomReservation>noofrooms=roomService.findAllReservations();
	    int len=noofrooms.size();
        return len;
}
  
//    @GetMapping("/findAvailableRooms")
//    public List<Room> getUserRating() {
//   	 
//    	Room r=new Room();
//    	
//    	Room ro=restTemplate.getForObject("http://roomservice/getAllRooms",Room[].class));
//		
//    	r.setRoomNo(ro.get(0))
  
	
    
//    UserModel usermodel =new UserModel();
//	usermodel.setUsername(authrequest.getUsername());
//	usermodel.setPassword(authrequest.getPassword());
//	
//	List<UserModel> usermodellist = Arrays.asList(restTemplate.getForObject("http://UserDetails/user/viewallusers",UserModel[].class));
//	System.out.println(usermodellist);
//	System.out.println(usermodel.getUsername());
//	int count = 0;
//	for(int i=0;i<usermodellist.size();i++)
//	{
//		System.out.println(usermodellist.get(i).getUsername());
//		if(usermodel.getUsername().equals(usermodellist.get(i).getUsername())) {
//			count++;
//			break;
//		}
			
	

}