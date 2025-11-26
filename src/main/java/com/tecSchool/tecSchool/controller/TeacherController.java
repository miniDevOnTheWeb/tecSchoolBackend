package com.tecSchool.tecSchool.controller;

import com.tecSchool.tecSchool.dto.TeacherDTO;
import com.tecSchool.tecSchool.dto.TeacherRequest;
import com.tecSchool.tecSchool.entity.Teacher;
import com.tecSchool.tecSchool.service.TeacherService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
	private final TeacherService teacherService;

	public TeacherController(TeacherService teacherService) {
		this.teacherService = teacherService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getTeacherById (@PathVariable UUID id) {
		TeacherDTO teacher = teacherService.getTeacherById(id);
		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Profesor encontrado",
				"teacher", teacher
		));
	}

	@GetMapping("/getTeachers")
	public ResponseEntity<?> getTeachers () {
		List<TeacherDTO> teachers = teacherService.getTeachers();
		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Lista de profesores",
				"teachers", teachers
		));
	}

	@PostMapping("/createTeacher")
	public ResponseEntity<?> createTeacher (@Valid @RequestBody TeacherRequest request) {
		TeacherDTO teacher = teacherService.createTeacher(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
				"message", "Profesor creado exitosamente",
				"teacher", teacher
		));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteTeacher (@PathVariable UUID id) {
		TeacherDTO teacher = teacherService.deleteTeacherById(id);
		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Profesor eliminado",
				"teacher", teacher
		));
	}
}
