package com.tecSchool.tecSchool.repository;

import com.tecSchool.tecSchool.entity.Room;
import com.tecSchool.tecSchool.enums.Grade;
import com.tecSchool.tecSchool.enums.Section;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RoomRepository extends JpaRepository<Room, UUID> {
    List<Room> getRoomsByTeacherId (UUID teacherId);
	boolean existsByRoomGradeAndRoomSection(Grade grade, Section section);
	boolean existsByIdAndSubjectId (UUID roomId, UUID subjectId);
}
