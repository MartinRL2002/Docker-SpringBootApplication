package com.mt.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class OperationsController {
	
	@GetMapping("/wish/{name}")
	public ResponseEntity<String> performOperation(@PathVariable String name) {
		return new ResponseEntity<String>("GOOD MORNING " + name,HttpStatus.OK);
	}
	
	@GetMapping("/home")
	public String showHome() {
		return "welcome";
	}

}
