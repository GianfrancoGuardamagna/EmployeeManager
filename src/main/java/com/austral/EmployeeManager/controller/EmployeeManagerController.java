package com.austral.EmployeeManager.controller;

import org.springframework.web.bind.annotation.*;
import com.austral.EmployeeManager.model.Employee;
import com.austral.EmployeeManager.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;

@RestController
@Tag(name = "Employee Management", description = "API for managing employees in the system")
public class EmployeeManagerController {

	@Autowired
	private EmployeeService employeeService;

	@GetMapping("/hello")
	@Operation(summary = "Health check endpoint", description = "Simple endpoint to verify the API is running")
	@ApiResponse(responseCode = "200", description = "API is running successfully")
	public String hello() {
		return "¡Hola desde Spring Boot!";
	}

	@PostMapping("/setEmployee")
	@Operation(summary = "Create a new employee", description = "Creates a new employee with auto-generated employee code")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Employee created successfully", 
			content = @Content(mediaType = "application/json", schema = @Schema(implementation = Employee.class))),
		@ApiResponse(responseCode = "400", description = "Invalid input data"),
		@ApiResponse(responseCode = "409", description = "Email already exists")
	})
	public ResponseEntity<?> setEmployee(
		@Parameter(description = "Employee data to create", required = true)
		@Valid @RequestBody Employee employee) {
		Employee newEmployee = employeeService.addEmployee(employee);
		return ResponseEntity.ok(newEmployee);
	}

	@DeleteMapping("/delEmployee/{employeeCode}")
	@Operation(summary = "Delete an employee", description = "Deletes an employee by their unique employee code")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Employee deleted successfully"),
		@ApiResponse(responseCode = "404", description = "Employee not found")
	})
	public ResponseEntity<?> delEmployee(
		@Parameter(description = "Unique employee code", required = true, example = "abc123-def456")
		@PathVariable String employeeCode) {
		employeeService.deleteEmployeeByCode(employeeCode);
		return ResponseEntity.ok("Employee deleted " + employeeCode + " successfully");
	}

	@GetMapping("/showEmployees")
	@Operation(summary = "Get all employees", description = "Retrieves a list of all employees in the system")
	@ApiResponse(responseCode = "200", description = "List of employees retrieved successfully",
		content = @Content(mediaType = "application/json", schema = @Schema(implementation = Employee.class)))
	public ResponseEntity<?> showEmployees() {
		return ResponseEntity.ok(employeeService.findAllEmployees());
	}

	@GetMapping("/showEmployee/{employeeCode}")
	@Operation(summary = "Get employee by code", description = "Retrieves a specific employee by their unique employee code")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Employee found successfully",
			content = @Content(mediaType = "application/json", schema = @Schema(implementation = Employee.class))),
		@ApiResponse(responseCode = "404", description = "Employee not found")
	})
	public ResponseEntity<?> showEmployee(
		@Parameter(description = "Unique employee code", required = true, example = "abc123-def456")
		@PathVariable String employeeCode) {
		return ResponseEntity.ok(employeeService.findEmployeeByCode(employeeCode));
	}

	@PutMapping("/updateEmployee")
	@Operation(summary = "Update an employee", description = "Updates an existing employee's information")
	@ApiResponses(value = {
		@ApiResponse(responseCode = "200", description = "Employee updated successfully",
			content = @Content(mediaType = "application/json", schema = @Schema(implementation = Employee.class))),
		@ApiResponse(responseCode = "400", description = "Invalid input data"),
		@ApiResponse(responseCode = "404", description = "Employee not found"),
		@ApiResponse(responseCode = "409", description = "Email already exists")
	})
	public ResponseEntity<?> updateEmployee(
		@Parameter(description = "Employee data to update", required = true)
		@Valid @RequestBody Employee employee) {
		Employee updatedEmployee = employeeService.updateEmployee(employee);
		return ResponseEntity.ok(updatedEmployee);
	}
}
