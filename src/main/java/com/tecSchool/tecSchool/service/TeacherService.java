package com.tecSchool.tecSchool.service;

import com.tecSchool.tecSchool.dto.TeacherRequest;
import com.tecSchool.tecSchool.entity.Teacher;
import com.tecSchool.tecSchool.repository.TeacherRepository;

import java.util.List;
import java.util.UUID;

public class TeacherService {
    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    public List<Teacher> getTeachers () {
        return teacherRepository.findAll();
    }

    public Teacher getTeacherById (UUID id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher Not Found"));

        return teacher;
    }

    public Teacher deleteTeacherById (UUID id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher Not Found"));

        teacherRepository.delete(teacher);

        return teacher;
    }

    public Teacher createTeacher (TeacherRequest teacherRequest) {
        Teacher teacher = new Teacher();
        teacher.setAge(teacherRequest.getAge());
        teacher.setName(teacherRequest.getName());
        teacher.setPassword(teacherRequest.getPassword());
        teacher.setKey(teacherRequest.getKey());

        Teacher saved = teacherRepository.save(teacher);

        return saved;
    }
}
