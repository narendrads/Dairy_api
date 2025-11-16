package com.ksdc.dairy.milkcollection;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
    "com.ksdc.dairy.milkcollection", // your local service
    "com.ksdc.dairy.util",           // from commonsutil
    "com.ksdc.dairy.factory",
    "com.ksdc.dairy.events"
})
@EntityScan(basePackages = {
    "com.ksdc.dairy.entity",
    "com.ksdc.dairy.milkcollection.entity"
})public class MilkCollectionServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(MilkCollectionServiceApplication.class, args);
    }
}
