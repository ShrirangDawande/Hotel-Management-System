package io.microservices.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import io.microservices.models.Room;

@Repository
public interface RoomRepo extends MongoRepository<Room, Integer>{

    public Room findById(int id);
    
    public Room findByRoomNo(int roomNo);

	public void deleteByRoomNo(int roomNo);

}
