package com.dce.clinic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing
public class ClinicApiApplication {
  public static void main(String[] args) {
    SpringApplication.run(ClinicApiApplication.class, args);
  }
}

