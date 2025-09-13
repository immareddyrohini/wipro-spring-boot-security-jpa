package com.gl.welcome;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class WelcomeController {
	 @RequestMapping("/welcome")
	  public String welcone() {
		  return "welcome";
	  }
	 
	 @RequestMapping("/first")
	  public String first() {
		  return "first";
	  }
}
