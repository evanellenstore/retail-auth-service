package com.retail.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class RetailAuthServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(RetailAuthServiceApplication.class, args);
	}

}
