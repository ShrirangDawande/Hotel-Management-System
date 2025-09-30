package com.reservation.controller;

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

import com.reservation.model.HallReservation;
import com.reservation.model.RoomReservation;
import com.reservation.service.HallService;

import ch.qos.logback.classic.Logger;


@RestController
@RequestMapping("/reservation/hall/")
@CrossOrigin("localhost:4200")
public class HallController {

    @Autowired
    private HallService hallService;

    Logger logger=(Logger) LoggerFactory.getLogger(HallController.class);

    @PostMapping("/postReservation")
    public HallReservation saveReservation(@RequestBody HallReservation reservation) {
    	
        logger.error("saveReservation() method is called succeffully");
        return hallService.saveReservation(reservation);
    }

    @GetMapping("/getReservation/id={hallNo}")
    public HallReservation findReservationByHallNo(@PathVariable("hallNo") int hallNo) {
    	
        logger.error("findReservationByHallNo() method is called succeffully");
        return hallService.findReservationByHallNo(hallNo);
    }
    
    @GetMapping("/getAllReservation")
    public List<HallReservation> findAllReservation() {

    	logger.error("findAllReservation() method is called succeffully");
        return hallService.findAllReservations();
    }
    
    @PutMapping("/updateReservation/id={hallNo}")
    public HallReservation updateReservation(@PathVariable("hallNo") int hallNo,@RequestBody HallReservation reservation) {
    	
        logger.error("updateReservation() method is called succeffully");
        return hallService.updateHall(hallNo, reservation);
    }
    
    @DeleteMapping("/deleteReservation/id={hallNo}")
    public void deleteRservationById(@PathVariable("hallNo") int hallNo){

    	logger.error("deleteRservationById() method is called succeffully");
    	hallService.deleteRerservation(hallNo);
    }
    
    @GetMapping("/noOfHallReservations")
  	public int getNoOfRooms() {
  	
      	List<HallReservation>noofrooms=hallService.findAllReservations();
  	    int len=noofrooms.size();
          return len;
  }

}