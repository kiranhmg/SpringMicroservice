package com.example.servermanage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServermanageApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServermanageApplication.class, args);
	}

}
