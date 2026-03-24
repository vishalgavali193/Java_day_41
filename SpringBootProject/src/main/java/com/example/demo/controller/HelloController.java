package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HelloController {

		@GetMapping("/")
		public String home(Model model) {
			model.addAttribute("message", "this is an example of Thymeleaf");
			model.addAttribute("age", 15);
			List<String> itemList=new ArrayList<>();
			itemList.add("Orange");
			itemList.add("Apple");
			itemList.add("Guava");
			model.addAttribute("itemList", itemList);
			model.addAttribute("name", "Sekhar Dash");
			
			
			return "Home";
		}
		@GetMapping("/home")
		public String showHome() {
			return "nextHome";
		}
		
		
		
	}