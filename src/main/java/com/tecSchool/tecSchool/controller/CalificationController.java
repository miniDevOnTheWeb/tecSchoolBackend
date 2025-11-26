package com.tecSchool.tecSchool.controller;

import com.tecSchool.tecSchool.dto.CalificationDTO;
import com.tecSchool.tecSchool.dto.GenerateTemplateRequest;
import com.tecSchool.tecSchool.dto.ModifyCalificationRequest;
import com.tecSchool.tecSchool.service.CalificationService;
import jakarta.validation.Valid;
import org.apache.poi.ss.usermodel.Workbook;
import org.hibernate.jdbc.Work;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/califications")
public class CalificationController {
	@Autowired
	private CalificationService calificationService;

	@PostMapping("/modifyCalification")
	public ResponseEntity<?> modifyCalification (@Valid @RequestBody ModifyCalificationRequest request) {
		CalificationDTO calification = calificationService.modifyCalification(request);

		return ResponseEntity.status(HttpStatus.OK).body(Map.of(
				"message", "Nota modificada exitosamente",
				"calification", calification
		));
	}

	@PostMapping("/generateTemplate/{id}")
	public ResponseEntity<?> generateTemplate (@Valid @RequestBody GenerateTemplateRequest request) {
		Workbook workbook = calificationService.generateTemplate(request);
		try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
			workbook.write(out);

			return ResponseEntity.status(HttpStatus.OK)
					.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=plantilla_alumnos.xlsx")
					.contentType(MediaType.parseMediaType("application/vnd.ms-excel"))
					.body(out.toByteArray());
		} catch (Exception e) {
			throw  new RuntimeException("Error en la generacion del archivo");
		}
	}
}
