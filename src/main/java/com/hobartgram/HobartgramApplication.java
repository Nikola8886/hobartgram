package com.hobartgram;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class HobartgramApplication {

	public static void main(String[] args) {
		SpringApplication.run(HobartgramApplication.class, args);
	}
}
