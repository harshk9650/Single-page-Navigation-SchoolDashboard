package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller

public class LinkController {
	@GetMapping("/l1")
	public String link1(Model model) {
		model.addAttribute("pic", "img1");
		return "Dashboard";
	}
	@GetMapping("/l2")
	public String link2(Model model) {
		model.addAttribute("pic", "img2");
		return "Dashboard";
	}
	@GetMapping("/l3")
	public String link3(Model model) {
		model.addAttribute("pic", "img3");
		return "Dashboard";
	}
}
