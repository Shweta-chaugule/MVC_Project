package com.nt.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
	
	 @RequestMapping("/")
	    public String defaultPage() {
	        return "redirect:/login";  // Always open loginForm.jsp first
	    }

	@RequestMapping("/index")
	public String index() {
		return "index";
	}
	
	@RequestMapping("/register")
	public String register() {
		return "register";
	}
	
	@RequestMapping("/update")
	public String update() {
		return "update";
	}
	@RequestMapping("/remove")
	public String remove() {
		return "remove";
	}
	@RequestMapping("/select")
	public String select(){
		return "select";
	}
	
}
