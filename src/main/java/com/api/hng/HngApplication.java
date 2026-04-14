package com.api.hng;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
public class HngApplication {

	public static void main(String[] args) {
		SpringApplication.run(HngApplication.class, args);
	}

}
