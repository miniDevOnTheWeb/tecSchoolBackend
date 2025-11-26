package com.tecSchool.tecSchool.repository;

import com.tecSchool.tecSchool.entity.Calification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CalificationRepository extends JpaRepository<Calification, UUID> {
	Optional<Calification> getByStudentIdAndSubjectId(UUID studentId, UUID subjectId);
	List<Calification> getByStudentId(UUID studentId);
}
