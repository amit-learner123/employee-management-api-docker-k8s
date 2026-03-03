package com.codemyth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;



@SpringBootApplication
@OpenAPIDefinition(
		info = @Info(
				title = "Employeeopen api",
				version = "1.0.0",
				description="Employee OPENAPI documentation"
				),
		servers = @Server(
				  url = "http://localhost:8080",
				  description="Employee OPEN API url"
				)
		)	
public class EmployesApicrudApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployesApicrudApplication.class, args);
	}

}
