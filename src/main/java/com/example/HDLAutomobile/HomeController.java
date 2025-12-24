package com.example.HDLAutomobile;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

	@GetMapping("/")
	public String home() {
		return "index";
	}

	@GetMapping("/about")
	public String about() {
		return "about";
	}

	@GetMapping("/products")
	public String products() {
		return "products";
	}

	@GetMapping("/contact")
	public String contact() {
		return "contact";
	}

	@PostMapping("/contact-submit")
	@ResponseBody
	public Map<String, String> submitContact(@RequestParam String name, @RequestParam String email,
			@RequestParam String message) {

		return Map.of("status", "success", "msg", "Thank you, we will contact you soon!");
	}

}
