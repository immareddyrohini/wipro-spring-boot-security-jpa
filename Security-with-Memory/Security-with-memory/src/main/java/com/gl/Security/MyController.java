package com.gl.Security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	@GetMapping("/admin/list")
	public String adminList() {
		return "I am admin list";
	}
	@PostMapping("/admin/add")
	public String adminAdd() {
		return "I am admin add";

}
	@GetMapping("/student/add")
	public String studentAdd() {
		return "I am student add";
	}
	@PostMapping("/student/list")
	public String studentList() {
		return "I am student list";
	}
	@GetMapping("/parent/list")
	public String parentList() {
		return "I am parent list";
	}
	@GetMapping("/general/contact")
	public String generalContact() {
		return "I am general";
	}
	@GetMapping("/gobal/welcome")
	public String gobalWelcome() {
		return "I am general";
	
}
}