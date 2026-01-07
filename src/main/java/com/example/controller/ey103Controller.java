package com.example.controller;


import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;
 
@RestController

public class ey103Controller {

	@GetMapping

	public String home() {

		return "welcome home";

	}
 
}

 