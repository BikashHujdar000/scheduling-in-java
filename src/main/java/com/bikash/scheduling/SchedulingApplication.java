package com.bikash.scheduling;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication

public class SchedulingApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SchedulingApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Database is Connected");
	}
}
