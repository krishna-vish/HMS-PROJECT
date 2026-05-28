package com.hospital.hospital_app.exception;

import java.time.Instant;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFoundException exc) {

		Map<String, Object> body = new HashMap<String, Object>();
		body.put("error", "NOT_FOUND");
		body.put("message", exc.getMessage());
		body.put("timestamp", Instant.now());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
		Map<String, String> fields = new HashMap<String, String>();

		for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
			fields.put(fe.getField(), fe.getDefaultMessage());
		}

		Map<String, Object> body = new HashMap<String, Object>();
		body.put("error", "VALIDATION_FAILED");
		body.put("fields", fields);
		body.put("timestamp", Instant.now());

		return ResponseEntity.badRequest().body(body);
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Map<String, Object>> handleConstraint(ConstraintViolationException ex) {
		Map<String, Object> body = new HashMap<String, Object>();
		body.put("error", "CONSTRAINT_VIOLATION");
		body.put("message", ex.getMessage());
		body.put("timestamp", Instant.now());
		return ResponseEntity.badRequest().body(body);
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, Object>> handleDataIntegrity(DataIntegrityViolationException ex) {
		Map<String, Object> body = new HashMap<String, Object>();
		body.put("error", "DATA_INTEGRITY");
		body.put("message", "Unique or foreign key constraint violated");
		body.put("timestamp", Instant.now());
		return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<Map<String, Object>> handleAccessDenied(AccessDeniedException ex) {
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("error", "FORBIDDEN");
		body.put("message", ex.getMessage() != null ? ex.getMessage() : "Access Denied");
		body.put("timestamp", Instant.now().toString());
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(body);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleGeneric(Exception ex) {
		ex.printStackTrace();
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("error", "INTERNAL_SERVER_ERROR");
		body.put("message", ex.getMessage());
		body.put("timestamp", Instant.now().toString());
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
	}

}
