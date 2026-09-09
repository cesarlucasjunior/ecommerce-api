package com.cesarlucasjunior.ecommerce;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcommerceApiApplication implements CommandLineRunner {

	public static void main(String[] args) {
		//TimeZone.setDefault(TimeZone.getTimeZone("TimeZone"));
		SpringApplication.run(EcommerceApiApplication.class, args);
	}

	public void run(String... args) throws Exception {		
	}
}
