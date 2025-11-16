package com.ksdc.dairy.milkrate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
		"com.ksdc.dairy.milkrate",
		"com.ksdc.dairy.util",
		"com.ksdc.dairy.factory"
		})
@EnableJpaRepositories(basePackages = "com.ksdc.dairy.milkrate.repository")
@EntityScan(basePackages = "com.ksdc.dairy.milkrate.entity")
public class MilkRateServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(MilkRateServiceApplication.class, args);
    }
}
