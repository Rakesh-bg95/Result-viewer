package com.result_viewer.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;


@Controller
@RequestMapping("/student")
public class StudentController {

	@GetMapping("/home")
	public String resulthomePage() {
		System.out.println("inside methode");
		return "index";
		
	}
	
}
