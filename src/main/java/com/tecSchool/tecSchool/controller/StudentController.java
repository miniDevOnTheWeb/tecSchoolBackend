package com.tecSchool.tecSchool.controller;

import com.tecSchool.tecSchool.dto.CalificationDTO;
import com.tecSchool.tecSchool.dto.StudentDTO;
import com.tecSchool.tecSchool.dto.StudentRequest;
import com.tecSchool.tecSchool.entity.Calification;
import com.tecSchool.tecSchool.entity.Student;
import com.tecSchool.tecSchool.service.CalificationService;
import com.tecSchool.tecSchool.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/students")
public class StudentController {
	private final StudentService studentService;
	private final CalificationService calificationService;

	public StudentController(StudentService studentService, CalificationService calificationService) {
		this.studentService = studentService;
		this.calificationService = calificationService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getStudentById (@PathVariable UUID id) {
		StudentDTO student = studentService.getStudentById(id);
		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Estudiante encontrado",
				"student", student
		));
	}

	@GetMapping("/getStudentsRankingByRoom/{id}")
	public ResponseEntity<?> getStudentsRankingByRoom (@PathVariable UUID id) {
		List<StudentDTO> students = studentService.getStudentsRankingByRoom(id);
		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Ranking de estudiantes por aula",
				"students", students
		));
	}

	@GetMapping("/getStudentsByRoom/{id}")
	public ResponseEntity<?> getStudentsByRoom (@PathVariable UUID id) {
		List<StudentDTO> students = studentService.getStudentsByRoomId(id);

		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Lista de estudiantes de el aula",
				"students", students
		));
	}

	@GetMapping("/getCalificationsByStudent/{id}")
	public ResponseEntity<?> getCalificationsByStudent (@PathVariable UUID id) {
		List<CalificationDTO> califications = calificationService.getCalificationsByStudent(id);

		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Lista de calificaciones del estudiante",
				"califications", califications
		));
	}

	@PostMapping("/createStudent")
	public ResponseEntity<?> createStudent (@Valid @RequestBody StudentRequest request) {
		StudentDTO student = studentService.createStudent(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
				"message", "Estudiante creado exitosamente",
				"student", student
		));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteStudent (@PathVariable UUID id) {
		StudentDTO student = studentService.deleteStudentById(id);
		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Estudiante eliminado",
				"student", student
		));
	}
}
