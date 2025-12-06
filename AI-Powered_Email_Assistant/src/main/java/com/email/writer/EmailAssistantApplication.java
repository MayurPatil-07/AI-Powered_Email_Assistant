package com.email.writer;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  // This enables component scanning
public class EmailAssistantApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmailAssistantApplication.class, args);
    }
}

