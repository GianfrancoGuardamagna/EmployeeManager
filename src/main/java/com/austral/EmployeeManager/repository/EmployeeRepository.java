package com.austral.EmployeeManager.repository;

import com.austral.EmployeeManager.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmployeeCode(String employeeCode);

    Optional<Employee> findEmployeeByEmployeeCode(String employeeCode);

    void deleteByEmployeeCode(String employeeCode);

}