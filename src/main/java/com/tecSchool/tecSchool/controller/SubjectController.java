package com.tecSchool.tecSchool.controller;

import com.tecSchool.tecSchool.dto.SubjectDTO;
import com.tecSchool.tecSchool.dto.SubjectRequest;
import com.tecSchool.tecSchool.entity.Subject;
import com.tecSchool.tecSchool.service.SubjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/subjects")
public class SubjectController {
	private final SubjectService subjectService;

	public SubjectController(SubjectService subjectService) {
		this.subjectService = subjectService;
	}

	@PostMapping("/createSubject")
	public ResponseEntity<?> createSubject (@Valid @RequestBody SubjectRequest request) {
		SubjectDTO subject = subjectService.createSubject(request);

		return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
				"message", "Materia creada exitosamente",
				"subject", subject
		));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteSubject (@PathVariable UUID id) {
		SubjectDTO subject = subjectService.deleteSubjectById(id);

		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Materia eliminada",
				"subject", subject
		));
	}

	@GetMapping("/getSubjects")
	public ResponseEntity<?> getSubjects () {
		List<SubjectDTO> subjects = subjectService.getSubjects();

		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Lista de materias",
				"subjects", subjects
		));
	}
}
