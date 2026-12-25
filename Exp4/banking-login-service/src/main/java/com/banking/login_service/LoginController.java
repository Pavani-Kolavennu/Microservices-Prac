package com.banking.login_service;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class LoginController 
{
	@GetMapping("/login") //http://localhost:8087/login
	public String loginPage()
	{
		return "login"; //Here login.html file will be invoked
	}
	@PostMapping("/login") //http://localhost:8087/login
	public String login(@RequestParam String uname,@RequestParam String pwd, Model model)
	{
		if("admin".equals(uname) && "admin123".equals(pwd))
		{
			String token = JWTUtil.generateToken(uname);
			model.addAttribute("token", token);
			return "home"; //invoke home.html file
		}
		model.addAttribute("message","Invalid Password or User Name");
		return "login"; //invoke login.html fileS
	}
}
