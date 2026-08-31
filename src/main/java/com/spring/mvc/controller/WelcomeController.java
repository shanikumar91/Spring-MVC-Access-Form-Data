package com.spring.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/electronic")
public class WelcomeController {
	@RequestMapping("/")
	public String greet() {
		System.out.println("Hare Krishna");
		return "welcome";
	}
	@RequestMapping("/reading")
	public String request(@RequestParam(name = "str") String name, Model model) {
		System.out.println("Radha Radha");
		model.addAttribute("Name", name);
		return "success";
	}

}
