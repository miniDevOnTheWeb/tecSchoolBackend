package com.tecSchool.tecSchool.controller;

import com.tecSchool.tecSchool.dto.StudentRequest;
import com.tecSchool.tecSchool.dto.TeacherRequest;
import com.tecSchool.tecSchool.entity.Teacher;
import com.tecSchool.tecSchool.service.StudentService;
import com.tecSchool.tecSchool.service.TeacherService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {
//	private final TeacherService teacherService;
//	private final StudentService studentService;
//
//	public UserController(TeacherService teacherService, StudentService studentService) {
//		this.teacherService = teacherService;
//		this.studentService = studentService;
//	}
//
//	@PostMapping("/createTeacher")
//	public ResponseEntity<?> createTeacher (@RequestBody @ModelAttribute TeacherRequest request) {
//		Teacher teacher = teacherService.createTeacher(request);
//		return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
//				"message", "Profesor creado exitosamente",
//				"teacher", teacher
//		));
//	}
//
//	@PostMapping("/createStudent")
//	public ResponseEntity<?> createStudent (@RequestBody @ModelAttribute StudentRequest request) {
//		com.tecSchool.tecSchool.entity.Student student = studentService.createStudent(request);
//		return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
//				"message", "Estudiante creado exitosamente",
//				"student", student
//		));
//	}
}
