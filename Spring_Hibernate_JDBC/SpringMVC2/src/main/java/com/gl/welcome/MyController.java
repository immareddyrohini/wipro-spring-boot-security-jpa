package com.gl.welcome;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MyController {
	 @RequestMapping("/sample")
	  public String sample() {
		  return "sample";
	  }
	 
	 
	 @GetMapping("/add")
	  public String add(@RequestParam("a") int a, @RequestParam("b") int b,Model model) {
		 int c = a+b;
		 System.out.println("C : "+ c);
		 model.addAttribute("answer",c);
		 return "add";
	  }
	 
	 @RequestMapping("/mul")
	 public String showMulForm() {
		 return "multiply";
	 }
	 
	 @PostMapping("/findmul")
	 public String findmul(@RequestParam("a") int a, @RequestParam("b") int b, Model model) {
		 int c = a*b;
		 model.addAttribute("answer",c);
		 return "mulanswer";
	 }
}
