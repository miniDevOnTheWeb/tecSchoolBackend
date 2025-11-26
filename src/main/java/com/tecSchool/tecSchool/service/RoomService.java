package com.tecSchool.tecSchool.service;

import com.tecSchool.tecSchool.dto.RoomDTO;
import com.tecSchool.tecSchool.dto.RoomRequest;
import com.tecSchool.tecSchool.entity.Room;
import com.tecSchool.tecSchool.entity.Subject;
import com.tecSchool.tecSchool.entity.Teacher;
import com.tecSchool.tecSchool.exception.DuplicatedException;
import com.tecSchool.tecSchool.exception.ResourceNotFoundException;
import com.tecSchool.tecSchool.mapper.RoomMapper;
import com.tecSchool.tecSchool.repository.RoomRepository;
import com.tecSchool.tecSchool.repository.SubjectRepository;
import com.tecSchool.tecSchool.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RoomService {
    private final RoomRepository roomRepository;
	private final TeacherRepository teacherRepository;
	private final SubjectRepository subjectRepository;

    public RoomService(RoomRepository roomRepository, TeacherRepository teacherRepository, SubjectRepository subjectRepository) {
        this.roomRepository = roomRepository;
        this.teacherRepository = teacherRepository;
		this.subjectRepository = subjectRepository;
	}

    public List<RoomDTO> getRooms () {
        return roomRepository.findAll().stream().map(RoomMapper::toDTO).toList();
    }

	public List<RoomDTO> getRoomsRanking () {
		List<Room> rooms = roomRepository.findAll();
		rooms.sort(Comparator.comparingDouble(Room::roomProm).reversed());
		return rooms.stream().map(RoomMapper::toDTO).toList();
	}

    public RoomDTO createRoom (RoomRequest roomRequest) {
		if(roomRepository.existsByRoomGradeAndRoomSection(roomRequest.getGrade(), roomRequest.getSection())) {
			throw new DuplicatedException("Ya existe un aula con el mismo grado y seccion");
		}

        Teacher teacher = teacherRepository.findById(roomRequest.getTeacherId())
                .orElseThrow(() -> new ResourceNotFoundException("Profesor no encontrado"));

        Room room = new Room();

        room.setRoomGrade(roomRequest.getGrade());
        room.setRoomSection(roomRequest.getSection());
        room.setLevel(roomRequest.getLevel());
        room.setTeacher(teacher);

		List<Subject> subjects = roomRequest.getSubjects()
				.stream()
				.map(id -> subjectRepository.findById(id).orElse(null))
				.filter(Objects::nonNull)
				.toList();

		room.setSubjects(subjects);

        Room saved = roomRepository.save(room);

		return RoomMapper.toDTO(saved);
    }

    public RoomDTO deleteRoom (UUID id) {
		Room room = roomRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Aula no encontrada"));

        roomRepository.delete(room);
		return RoomMapper.toDTO(room);
    }

    public List<RoomDTO> getRoomsByTeacher (UUID id) {
        return roomRepository.getRoomsByTeacherId(id).stream().map(RoomMapper::toDTO).toList();
    }
}