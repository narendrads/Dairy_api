package com.ksdc.dairy.farmer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
		"com.ksdc.dairy.farmer",
		"com.ksdc.dairy.util",
		"com.ksdc.dairy.factory"
		})
@EnableJpaRepositories(basePackages = "com.ksdc.dairy.farmer.repository")
@EntityScan(basePackages = "com.ksdc.dairy.farmer.entity")
public class FarmerServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(FarmerServiceApplication.class, args);
	}
}
