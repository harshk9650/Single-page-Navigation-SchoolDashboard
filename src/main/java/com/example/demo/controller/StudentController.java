package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller


public class StudentController {
	
	@GetMapping("/student")
	public String student(Model model) {
		model.addAttribute("title","Student");
		model.addAttribute("name","t1");
		model.addAttribute("course","t2");
		model.addAttribute("course","t2");
		model.addAttribute("course","t2");
		model.addAttribute("course","t2");
		return "Dashboard";
	}
}
