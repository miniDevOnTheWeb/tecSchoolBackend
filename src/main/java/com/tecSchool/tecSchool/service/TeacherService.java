package com.tecSchool.tecSchool.service;

import com.tecSchool.tecSchool.dto.TeacherDTO;
import com.tecSchool.tecSchool.dto.TeacherRequest;
import com.tecSchool.tecSchool.entity.Teacher;
import com.tecSchool.tecSchool.enums.Role;
import com.tecSchool.tecSchool.exception.ResourceNotFoundException;
import com.tecSchool.tecSchool.mapper.TeacherMapper;
import com.tecSchool.tecSchool.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    public List<TeacherDTO> getTeachers () {
        return teacherRepository.findAll().stream().map(TeacherMapper::toDTO).toList();
    }

    public TeacherDTO getTeacherById (UUID id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profesor no encontrado"));

        return TeacherMapper.toDTO(teacher);
    }

    public TeacherDTO deleteTeacherById (UUID id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profesor no encontrado"));

        teacherRepository.delete(teacher);

        return TeacherMapper.toDTO(teacher);
    }

    public TeacherDTO createTeacher (TeacherRequest teacherRequest) {
        Teacher teacher = new Teacher();
        teacher.setAge(teacherRequest.getAge());
        teacher.setName(teacherRequest.getName());
        teacher.setPassword(teacherRequest.getPassword());
        teacher.setAccessKey(teacherRequest.getKey());
		teacher.setRole(Role.TEACHER);

        Teacher saved = teacherRepository.save(teacher);

        return TeacherMapper.toDTO(saved);
    }
}
