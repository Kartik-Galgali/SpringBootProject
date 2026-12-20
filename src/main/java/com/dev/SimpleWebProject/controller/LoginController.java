package com.dev.SimpleWebProject.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class LoginController {

	@RequestMapping("/login")
	public String login() {
		return "Login Page..";
	}

}
