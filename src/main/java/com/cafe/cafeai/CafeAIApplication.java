package com.cafe.cafeai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CafeAIApplication {
	public static void main(String[] args) {
		SpringApplication.run(CafeAIApplication.class, args);
		System.out.println("🚀 Cafe AI Application Started!");
		System.out.println("📍 http://localhost:8080/api/menu");
	}
}