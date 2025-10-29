package com.austral.EmployeeManager.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Employee Management API",
        description = "REST API for managing employees in an enterprise system. " +
                     "This API allows you to create, read, update, and delete employee records.",
        version = "1.0.0",
        contact = @Contact(
            name = "Development Team",
            email = "dev@company.com",
            url = "https://company.com"
        ),
        license = @License(
            name = "MIT License",
            url = "https://opensource.org/licenses/MIT"
        )
    ),
    servers = {
        @Server(
            description = "Local Development Server",
            url = "http://localhost:8080"
        ),
        @Server(
            description = "Production Server",
            url = "https://api.company.com"
        )
    }
)
public class OpenApiConfig {
    // Configuration class for OpenAPI/Swagger documentation
    // All configuration is done through annotations above
}
