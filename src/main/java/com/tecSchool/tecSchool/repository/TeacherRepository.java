package com.tecSchool.tecSchool.repository;

import com.tecSchool.tecSchool.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TeacherRepository extends JpaRepository<Teacher, UUID> {
}
