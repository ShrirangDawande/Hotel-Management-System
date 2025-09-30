package io.microservices;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import io.microservices.models.Room;
import io.microservices.repository.RoomRepo;
import io.microservices.services.RoomService;

@RunWith(SpringRunner.class)
@SpringBootTest
public class RoomManagementServicesApplicationTests {

	@Autowired
	private RoomService roomService;
	
	@MockBean
	private RoomRepo roomRepo;
	
	@Test
	public void viewAllTest() {
		when(roomRepo.findAll()).thenReturn(Stream.of(new Room(13,"AC",1000,"yes","meal"),new Room(16,"no-AC",1200,"no","meal")).collect(Collectors.toList()));
		assertEquals(2, roomService.getAllRoom().size());
	}
	
	@Test
	public void getRoomByRoomNoTest() {
		int roomNo=92;
		when(roomRepo.findByRoomNo(roomNo)).thenReturn((Room) Stream.of(new Room(92,"AC",1000,"yes","meal")).collect(Collectors.toList())); 
		assertEquals(1, ((List<Room>) roomService.getRoomByRoomNo(roomNo)).size());
	}
	
	@Test
	public void addRoomsTest() {
		Room room=new Room(92,"AC",1000,"yes","meal");
		when(roomRepo.save(room)).thenReturn(room);
		assertEquals(room,roomService.addRoom(room));
	}
	
	@Test
	public void deleteRoomTest() {
		Room room=new Room(92,"AC",1000,"yes","meal");
        roomService.deleteRoom(92);
        verify(roomRepo,times(1)).delete(room);
        
}

}
