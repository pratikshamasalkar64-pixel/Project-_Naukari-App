package com.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jobportal.model.User;
import com.jobportal.service.ApplicationService;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;

@Controller
public class UserController {
	
	@Autowired
    private UserService userService;
	
	//HomePage
	@GetMapping("/")
	public String home() {
		return "index";
	}
	
	//Register page
	@GetMapping("/register")
    public String  showRegister(Model model) {
	model.addAttribute("user", new User ());
	return  "register";
}
	//save User
	@PostMapping("/saveUser")
    public String  saveUser(@ModelAttribute User user) {
	user.setRole("USER");
	userService.registerUser(user);
	return  "redirect:/login";
}
    
	//Login page
	@GetMapping("/login")
    public String  showLogin() {
	return  "login";
}
	
	//Login Process
	@PostMapping("/loginUser")
    public String  loginUser(@RequestParam  String email,@RequestParam String password,Model model) {
	User user=userService.login(email, password);
	
	if(user !=null) {
		return "dashboard";
	}
	else {
		model.addAttribute("error","Invalid Email or Password");
		return "login";
	}
}
	

       
  
}

