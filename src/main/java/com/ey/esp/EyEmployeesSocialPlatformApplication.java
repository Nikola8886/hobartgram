package com.ey.esp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class EyEmployeesSocialPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.run(EyEmployeesSocialPlatformApplication.class, args);
	}

}
