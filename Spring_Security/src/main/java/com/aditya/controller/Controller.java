package com.aditya.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

	@GetMapping("/hello")
	public String hello() {

		return "hey, guys wellcome to my spring security...";
	}

	@GetMapping("/wellcome")
	public String wellcome() {

		return "Wellcome to my 2nd API, Spring Security Application...";

	}

	// ===================== PUBLIC =====================

	@GetMapping("/public/hello")
	public String publicApi() {
		return "Public API - No authentication required";
	}

	// ===================== USER =====================

	@GetMapping("/user/data")
	public String userApi() {
		return "User API - USER & ADMIN can access";
	}

	// ===================== ADMIN =====================

	@GetMapping("/admin/data")
	public String adminApi() {
		return "Admin API - ONLY ADMIN can access";

	}
}
