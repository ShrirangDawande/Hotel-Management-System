package com.reservation.service;

import java.util.List;
import com.reservation.model.HallReservation;
import com.reservation.repository.HallRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HallService {
	
	 @Autowired
    private HallRepository hallRepository;

    public HallReservation saveReservation(HallReservation reservation) {
        return hallRepository.save(reservation);
    }

    public HallReservation findReservationByHallNo(int hallNo) {
        return hallRepository.findByHallNo(hallNo);
    }
    
    public HallReservation updateHall(int hallNo, HallReservation reservation) {
		HallReservation r=hallRepository.findByHallNo(hallNo);
		
		r.setHallNo(reservation.getHallNo());
		r.setUserName(reservation.getUserName());
		r.setHallType(reservation.getHallType());
		r.setMobileNo(reservation.getMobileNo());
		r.setCheckinDate(reservation.getCheckinDate());
		r.setCheckoutDate(reservation.getCheckoutDate());

		hallRepository.save(r);
		return r;
	}
    
    public void deleteRerservation(int hallNo) {
         hallRepository.deleteByHallNo(hallNo);
    }

	public List<HallReservation> findAllReservations() {
        return hallRepository.findAll();
        
	}
}
	


