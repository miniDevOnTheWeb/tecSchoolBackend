package com.tecSchool.tecSchool.repository;

import com.tecSchool.tecSchool.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AdminRepository extends JpaRepository<Admin, UUID> {
}
