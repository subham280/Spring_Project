package com.qsp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class ProudectServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProudectServiceApplication.class, args);
	}

}
