package com.example.patientservice;

import org.springframework.boot.SpringApplication;
import org.testcontainers.utility.TestcontainersConfiguration;

public class TestPatientServiceApplication {

	public static void main(String[] args) {
		SpringApplication.from(PatientServiceApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
