package com.sjprogramming.springmysqlex;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

public class cseController {
	@RestController
	public class Csecontroller {
		@GetMapping("/home")
		public String rocks() {
			return "Welcome to Jenkins AWS";
		}
		
		@GetMapping("/cse")
		public String rocks1() {
			return "Welcome to Third year cse";
		}
	}
}
