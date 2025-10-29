package com.austral.EmployeeManager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Employee entity representing an employee in the system")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique identifier for the employee (auto-generated)", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Name is mandatory")
    @Column(nullable = false)
    @Schema(description = "Full name of the employee", example = "John Doe", required = true)
    private String name;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email must be valid")
    @Column(nullable = false, unique = true)
    @Schema(description = "Email address of the employee (must be unique)", example = "john.doe@company.com", required = true)
    private String email;

    @NotBlank(message = "Job Title is mandatory")
    @Schema(description = "Job title or position of the employee", example = "Software Developer", required = true)
    private String jobTitle;

    @NotBlank(message = "Phone is mandatory")
    @Schema(description = "Phone number of the employee", example = "+1234567890", required = true)
    private String phone;

    @Schema(description = "URL to employee's profile image", example = "https://example.com/images/john.jpg")
    private String imageUrl;

    @Column(nullable = false, updatable = false)
    @Schema(description = "Unique employee code (auto-generated UUID)", example = "abc123-def456-ghi789", accessMode = Schema.AccessMode.READ_ONLY)
    private String employeeCode;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Long getId() {
        return id;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }
}