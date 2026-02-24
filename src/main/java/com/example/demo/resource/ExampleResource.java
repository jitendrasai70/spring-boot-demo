package com.example.demo.resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/example")
public class ExampleResource {
	
	
	@GetMapping("/one")
	public String getMapping() {
		return "Hi Developer";
	}

}
