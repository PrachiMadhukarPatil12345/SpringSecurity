package com.prachi.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestControllerSecurity
{
	@GetMapping("/welcome")
	public String Welcome()
	{
		return "Welcome";
	}
	
	
	@GetMapping("/signin")
	public String signin()
	{
		
		return "You are Signed in";
	}
	
	@GetMapping("/admin")
	public String admin()
	{
		return "Welcome Admin";
	}
	
	@GetMapping("/user")
	public String user()
	{
		return "Welcome User";
	}
	
	@GetMapping("/contact")
	public String contact()
	{
		return "8600531304";
	}
}


