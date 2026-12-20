package com.dev.SimpleWebProject.controller;

//import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@Controller
public class HomeController {

	@RequestMapping("/")
//	@ResponseBody //If class has *@Controller* use Response Body or call *@RestController* if we not need to use it
	public String greet() {
		return "Welcome to Project";
	}
	
	@RequestMapping("/about") //@RequestMapping is used when we need to call localhost:8080/about
	public String about() {
		return "We don't teach, wer Educate!!";
	}
}
