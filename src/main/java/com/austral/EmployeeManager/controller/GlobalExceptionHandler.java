package com.austral.EmployeeManager.controller;

import com.austral.EmployeeManager.error.ErrorResponse;
import com.austral.EmployeeManager.error.ResourceNotFoundException;
import com.austral.EmployeeManager.error.EmailAlreadyExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;

import io.swagger.v3.oas.annotations.Hidden;
import java.util.stream.Collectors;

@RestControllerAdvice
@Hidden // Hide this from Swagger UI since it's internal error handling
public class GlobalExceptionHandler {
	
	/**
	 * Handles ResourceNotFoundException when an employee is not found
	 * Returns HTTP 404 Not Found
	 */
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
		ErrorResponse error = new ErrorResponse(
			HttpStatus.NOT_FOUND.value(),
			ex.getMessage()
		);
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
	}
	
	/**
	 * Handles EmailAlreadyExistsException when trying to register a duplicate email
	 * Returns HTTP 409 Conflict
	 */
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ErrorResponse> handleEmailAlreadyExists(EmailAlreadyExistsException ex) {
		ErrorResponse error = new ErrorResponse(
			HttpStatus.CONFLICT.value(),
			ex.getMessage()
		);
		return new ResponseEntity<>(error, HttpStatus.CONFLICT);
	}
	
	/**
	 * Handles validation errors from @Valid annotations
	 * Returns HTTP 400 Bad Request with field-specific error messages
	 */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
		String message = ex.getBindingResult()
			.getFieldErrors()
			.stream()
			.map(error -> error.getField() + ": " + error.getDefaultMessage())
			.collect(Collectors.joining(", "));
			
		ErrorResponse error = new ErrorResponse(
			HttpStatus.BAD_REQUEST.value(),
			message
		);
		return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
	}
	
	/**
	 * Handles any unexpected exceptions
	 * Returns HTTP 500 Internal Server Error
	 */
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
		ErrorResponse error = new ErrorResponse(
			HttpStatus.INTERNAL_SERVER_ERROR.value(),
			"Error interno del servidor"
		);
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}