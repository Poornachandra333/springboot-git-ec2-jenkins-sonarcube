package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Teacher {
	
	
	@GetMapping("/sub")
	public String science() {
		return "This subject is Science";
	}
	
}
