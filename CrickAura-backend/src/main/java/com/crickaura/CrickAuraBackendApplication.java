package com.crickaura;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrickAuraBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrickAuraBackendApplication.class, args);
		System.err.println("Welcome to CrickAura");
	}

}
