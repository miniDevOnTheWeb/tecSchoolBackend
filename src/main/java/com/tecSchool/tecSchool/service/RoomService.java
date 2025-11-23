package com.tecSchool.tecSchool.service;

import com.tecSchool.tecSchool.dto.RoomRequest;
import com.tecSchool.tecSchool.entity.Room;
import com.tecSchool.tecSchool.entity.Teacher;
import com.tecSchool.tecSchool.repository.RoomRepository;
import com.tecSchool.tecSchool.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RoomService {
    private final RoomRepository roomRepository;
    private final TeacherRepository teacherRepository;

    public RoomService(RoomRepository roomRepository, TeacherRepository teacherRepository) {
        this.roomRepository = roomRepository;
        this.teacherRepository = teacherRepository;
    }

    public List<Room> getRooms () {
        return roomRepository.findAll();
    }

    public Room createRoom (RoomRequest roomRequest) {
        Teacher teacher = teacherRepository.findById(roomRequest.getTeacherId())
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        Room room = new Room();

        room.setRoomGrade(roomRequest.getGrade());
        room.setRoomSection(roomRequest.getSection());
        room.setLevel(roomRequest.getLevel());
        room.setTeacher(teacher);
        room.setSubjects(roomRequest.getSubjects());

        Room saved = roomRepository.save(room);

        return saved;
    }

    public void deleteRoom (UUID id) {
        roomRepository.deleteById(id);
    }

    public List<Room> getRoomsByTeacher (UUID id) {
        return roomRepository.getRoomsByTeacherId(id);
    }
}