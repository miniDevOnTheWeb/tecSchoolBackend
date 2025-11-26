package com.tecSchool.tecSchool.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import tools.jackson.databind.exc.InvalidFormatException;

import java.util.Map;
import java.util.Objects;

@ControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> basicExceptionHandler (Exception ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
				"message", ex.getMessage()
		));
	}

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<?> runtimeExceptionHandler (RuntimeException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
				"message", ex.getMessage()
		));
	}

	@ExceptionHandler(DuplicatedException.class)
	public ResponseEntity<?> duplicatedExceptionHandler (DuplicatedException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
				"message", ex.getMessage()
		));
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> resourceNotFoundExceptionHandler (ResourceNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
				"message", ex.getMessage()
		));
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<?> invalidEnumExceptionHandler (HttpMessageNotReadableException ex) {
		if(ex.getCause() instanceof InvalidFormatException cause && cause.getTargetType().isEnum()) {
			String field = cause.getPath().get(0).getPropertyName();

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
					"message", "El campo " + field + " no es valido"
			));
		}

		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
				"message", "Error en la request"
		));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> basicExceptionHandler (MethodArgumentNotValidException ex) {
		String error = Objects.requireNonNull(ex.getFieldError()).getDefaultMessage();
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
				"message", error != null ? error : "Error desconocido"
		));
	}
}

