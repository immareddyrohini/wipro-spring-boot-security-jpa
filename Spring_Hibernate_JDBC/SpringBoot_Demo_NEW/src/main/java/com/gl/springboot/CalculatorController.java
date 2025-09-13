package com.gl.springboot;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {
	//http://localhost:8081/add?a=10&b=5
 @GetMapping("/add")
 public String add(@RequestParam int a, @RequestParam int b) {
	 int c = a+b;
	 return "Add Answer is :" + c;
 }
//http://localhost:8081/addnew?a=10&b=5
 @GetMapping("/addnew")
 public ResponseEntity<String> addnew(@RequestParam int a , @RequestParam int b){
	 return ResponseEntity.status(HttpStatus.OK).body("Add:"+ (a+b) );
 } 
 
//http://localhost:8081/subnew?a=10&b=5
@GetMapping("/subnew")
public ResponseEntity<String> subnew(@RequestParam int a , @RequestParam int b){
	if(a<b) {
		 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("B must be greater than A");
	}
	 return ResponseEntity.status(HttpStatus.OK).body("sub:"+ (a-b) );
}  
//http://localhost:8081/sub?a=10&b=5
 @GetMapping("/sub")
 public String sub(@RequestParam int a, @RequestParam int b) {
	 int c = a-b;
	 return "Sub Answer is :" + c;
 }
//http://localhost:8081/mul/{10}/{20}
 @GetMapping("/mul")
 public String mul(@PathVariable int a, @PathVariable int b) {
	 int c = a*b;
	 return "Mul Answer is :" + c;
 }
 
//http://localhost:8081/div?a=10&b=5
@GetMapping("/div")
public String div(@RequestParam int a, @RequestParam int b) {
	 return "div Answer is :" + (a/b);
}

//http://localhost:8081/divnew?a=10&b=5
@GetMapping("/divnew")
public ResponseEntity<String> divnew(@RequestParam int a , @RequestParam int b){
	if(b==0) {
		 return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("B should not be 0.");
	}
	 return ResponseEntity.status(HttpStatus.OK).body("sub:"+ (a/b) );
}  
//http://localhost:8081/login/{admin}{admin}
@GetMapping("/login/{username}/{password}")
public String login(@PathVariable String username, @PathVariable String password){
	if("admin".equals(username) && "admin".equals(password)) {
		return "Login Successfully";
	}
	else {
		return "Invalid...Login again";
	}
}  
//http://localhost:8081/newlogin?username="admin"&password="admin"
@GetMapping("/newlogin")
public ResponseEntity<String> newlogin(@RequestParam String username, @RequestParam String password){
	if("admin".equals(username) && "admin".equals(password)) {
		return ResponseEntity.status(HttpStatus.OK).body("Login Successfully");
	}
	else {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid...Login again");
	}
}  
}



