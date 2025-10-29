package com.austral.EmployeeManager.controller;

import org.springframework.web.bind.annotation.*;
import com.austral.EmployeeManager.model.Employee;
import com.austral.EmployeeManager.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

@RestController
public class EmployeeManagerController {

	@Autowired
	private EmployeeService employeeService;

	// It should be a validation from who is requesting the data

	@GetMapping("/hello")
	public String hello() {
		return "¡Hola desde Spring Boot!";
	}

	@PostMapping("/setEmployee")
	public ResponseEntity<?> setEmployee(@Valid @RequestBody Employee employee) {
		Employee newEmployee = employeeService.addEmployee(employee);
		return ResponseEntity.ok(newEmployee);
	}

	@DeleteMapping("/delEmployee/{employeeCode}")
	public ResponseEntity<?> delEmployee(@PathVariable String employeeCode) {
		employeeService.deleteEmployeeByCode(employeeCode);
		return ResponseEntity.ok("Employee deleted " + employeeCode + " successfully");
	}

	@GetMapping("/showEmployees")
	public ResponseEntity<?> showEmployees() {
		return ResponseEntity.ok(employeeService.findAllEmployees());
	}

	@GetMapping("/showEmployee/{employeeCode}")
	public ResponseEntity<?> showEmployee(@PathVariable String employeeCode) {
		return ResponseEntity.ok(employeeService.findEmployeeByCode(employeeCode));
	}

	@PutMapping("/updateEmployee")
	public ResponseEntity<?> updateEmployee(@Valid @RequestBody Employee employee) {
		Employee updatedEmployee = employeeService.updateEmployee(employee);
		return ResponseEntity.ok(updatedEmployee);
	}
}
