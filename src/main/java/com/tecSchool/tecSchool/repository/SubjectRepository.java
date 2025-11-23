package com.tecSchool.tecSchool.repository;

import com.tecSchool.tecSchool.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SubjectRepository extends JpaRepository<Subject, UUID> {
}
