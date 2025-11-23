package com.tecSchool.tecSchool.repository;

import com.tecSchool.tecSchool.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RoomRepository extends JpaRepository<Room, UUID> {
    List<Room> getRoomsByTeacherId (UUID teacherId);
}
