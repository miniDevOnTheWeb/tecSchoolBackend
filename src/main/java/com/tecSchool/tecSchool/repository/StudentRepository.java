package com.tecSchool.tecSchool.repository;

import com.tecSchool.tecSchool.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface StudentRepository extends JpaRepository<Student, UUID> {
    public List<Student> getStudentsByRoomId (UUID roomId);
}
