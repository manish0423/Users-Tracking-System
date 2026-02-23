package com.recordsystem.users;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class UsersApplication {


	public static void main(String[] arg) {
		SpringApplication.run(UsersApplication.class, arg);
        System.out.println();

	}

}
