package com.nt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class I18NController {

	@GetMapping("/")
	public String WelcomeScreen() {
		return "welcome";
	}
	
}
