package com.tecSchool.tecSchool.service;

import com.tecSchool.tecSchool.dto.StudentRequest;
import com.tecSchool.tecSchool.dto.TeacherRequest;
import com.tecSchool.tecSchool.entity.Calification;
import com.tecSchool.tecSchool.entity.Room;
import com.tecSchool.tecSchool.entity.Student;
import com.tecSchool.tecSchool.entity.Teacher;
import com.tecSchool.tecSchool.repository.CalificationRepository;
import com.tecSchool.tecSchool.repository.RoomRepository;
import com.tecSchool.tecSchool.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    public List<Student> getStudentsByRoomId (UUID id) {
        return studentRepository.getStudentsByRoomId(id);
    }

    public Student getStudentById(UUID id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student Not Found"));

        return student;
    }

    public Student deleteStudentById (UUID id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher Not Found"));

        studentRepository.delete(student);

        return student;
    }

    public Student createStudent (StudentRequest studentRequest) {
        Room room =  roomRepository.findById(studentRequest.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room not found"));
        Student student = new Student();

        student.setAge(studentRequest.getAge());
        student.setName(studentRequest.getName());
        student.setKey(studentRequest.getKey());
        student.setPassword(studentRequest.getPassword());
        student.setRoom(room);

        Student saved = studentRepository.save(student);

        List<Calification> califications = room.getSubjects().stream()
                .map(subject -> {
            Calification c = new Calification();
            c.setStudent(saved);
            c.setSubject(subject);
            return c;
        }).toList();

        saved.setCalifications(califications);
        calificationRepository.saveAll(califications);

        return saved;
    }
}
