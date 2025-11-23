package com.ecommerse.db_connectivity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class DbConnectivityApplication {
	public static void main(String[] args) {
		SpringApplication.run(DbConnectivityApplication.class, args);
	}

}
