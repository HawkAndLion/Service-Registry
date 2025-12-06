package com.epam.trainer_workload_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.security.SecureRandom;
import java.util.Base64;

@SpringBootApplication(scanBasePackages = "com.epam.trainer_workload_service")
public class TrainerWorkloadServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrainerWorkloadServiceApplication.class, args);
//		byte[] keyBytes = new byte[32]; // 256-bit key
//		new SecureRandom().nextBytes(keyBytes);
//		String base64Secret = Base64.getEncoder().encodeToString(keyBytes);
//		System.out.println("Base64 Secret: " + base64Secret);
	}

}
