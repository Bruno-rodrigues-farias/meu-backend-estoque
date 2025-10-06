package com.leitor.bruno;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "*")
@SpringBootApplication
public class BrunoApplication {

	public static void main(String[] args) {
		SpringApplication.run(BrunoApplication.class, args);
	}

}
