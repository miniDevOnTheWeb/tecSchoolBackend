package com.tecSchool.tecSchool.service;

import com.tecSchool.tecSchool.dto.StudentDTO;
import com.tecSchool.tecSchool.dto.StudentRequest;
import com.tecSchool.tecSchool.dto.TeacherRequest;
import com.tecSchool.tecSchool.entity.Calification;
import com.tecSchool.tecSchool.entity.Room;
import com.tecSchool.tecSchool.entity.Student;
import com.tecSchool.tecSchool.entity.Teacher;
import com.tecSchool.tecSchool.enums.Role;
import com.tecSchool.tecSchool.exception.ResourceNotFoundException;
import com.tecSchool.tecSchool.mapper.StudentMapper;
import com.tecSchool.tecSchool.repository.CalificationRepository;
import com.tecSchool.tecSchool.repository.RoomRepository;
import com.tecSchool.tecSchool.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final RoomRepository roomRepository;
    private final CalificationRepository calificationRepository;

    public StudentService(StudentRepository studentRepository, RoomRepository roomRepository, CalificationRepository calificationRepository) {
        this.studentRepository = studentRepository;
        this.roomRepository = roomRepository;
        this.calificationRepository = calificationRepository;
    }

    public List<StudentDTO> getStudentsByRoomId (UUID id) {
        return studentRepository.getStudentsByRoomId(id).stream().map(StudentMapper::toDTO).toList();
    }

    public StudentDTO getStudentById(UUID id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));

		return StudentMapper.toDTO(student);
    }

    public StudentDTO deleteStudentById (UUID id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado"));

        studentRepository.delete(student);

        return StudentMapper.toDTO(student);
    }

    public StudentDTO createStudent (StudentRequest studentRequest) {
        Room room =  roomRepository.findById(studentRequest.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Aula no encontrada"));
        Student student = new Student();

        student.setAge(studentRequest.getAge());
        student.setName(studentRequest.getName());
        student.setAccessKey(studentRequest.getKey());
        student.setPassword(studentRequest.getPassword());
		student.setRole(Role.STUDENT);
        student.setRoom(room);

        Student saved = studentRepository.save(student);

        room.getSubjects().forEach(subject -> {
            Calification c = new Calification();
            c.setStudent(saved);
            c.setSubject(subject);
			saved.getCalifications().add(c);
        });

		Student created = studentRepository.save(saved);

        return StudentMapper.toDTO(created);
    }

	public List<StudentDTO> getStudentsRankingByRoom (UUID roomId) {
		Room room = roomRepository.findById(roomId)
				.orElseThrow(() -> new ResourceNotFoundException("El aula no existe"));

		return room.getStudents().stream()
				.sorted(Comparator.comparingDouble(Student::studentProm).reversed())
				.map(StudentMapper::toDTO)
				.toList();
	}
}
