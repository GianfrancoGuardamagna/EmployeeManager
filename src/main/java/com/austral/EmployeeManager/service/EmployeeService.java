package com.austral.EmployeeManager.service;

import com.austral.EmployeeManager.model.Employee;
import com.austral.EmployeeManager.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    // Crear empleado
    @Transactional
    public Employee addEmployee(Employee employee) {
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("The email is already registered");
        }
        employee.setEmployeeCode(UUID.randomUUID().toString());
        return employeeRepository.save(employee);
    }

    // Eliminar empleado
    @Transactional
    public void deleteEmployeeByCode(String employeeCode) {
        if (!employeeRepository.existsByEmployeeCode(employeeCode)) {
            throw new RuntimeException("The employee is not registered");
        }
        employeeRepository.deleteByEmployeeCode(employeeCode);
    }

    // Actualizar empleado
    @Transactional
    public Employee updateEmployee(Employee employee) {
        Employee existing = employeeRepository.findEmployeeByEmployeeCode(employee.getEmployeeCode())
                .orElseThrow(() -> new RuntimeException("Employee not found with code: " + employee.getEmployeeCode()));

        if (!existing.getEmail().equals(employee.getEmail()) && employeeRepository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("The email is already registered");
        }

        employee.setId(existing.getId());
        employee.setEmployeeCode(existing.getEmployeeCode());

        return employeeRepository.save(employee);
    }

    // Obtener todos los empleados
    public List<Employee> findAllEmployees() {
        return employeeRepository.findAll();
    }

    // Obtener empleado por código
    public Employee findEmployeeByCode(String code) {
        return employeeRepository.findEmployeeByEmployeeCode(code)
                .orElseThrow(() -> new RuntimeException("Employee not found with code: " + code));
    }
}