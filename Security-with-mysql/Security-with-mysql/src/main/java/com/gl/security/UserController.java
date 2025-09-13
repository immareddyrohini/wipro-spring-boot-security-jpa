package com.gl.security;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@RestController
public class UserController {
	
	@Autowired
	UserRepo userRepo;
	
	@Autowired
	RoleRepo roleRepo;

	@Autowired
	BCryptPasswordEncoder encoder;
	
	@PostMapping("/create-role")
	public String createRole(String name) {
		if (roleRepo.findByName(name).isEmpty()) {
			Role role = new Role(name);
			roleRepo.save(role);
			return "Role created";
		} else {
			return "Role name already taken";
		}
	}
	
	@PostMapping("/create-user")
	public String createUser(String username, String password, String roleName) {
		if (roleRepo.findByName(roleName).isEmpty()) {
			return "Invalid role";
		}
		Role role = roleRepo.findByName(roleName).get();
		if (userRepo.findByUsername(username).isEmpty()) {
			// ✅ encode password before saving
			User user = new User(username, password);
			user.setPassword(encoder.encode(password));
			//String encodedPassword = passwordEncoder.encode(password);
			//User user = new User(username, password);
			Set<Role> myRoles = new HashSet<>();
			myRoles.add(role);
			user.setRoles(myRoles);
			userRepo.save(user);
			return "User created";
		} else {
			return "username is already taken";
		}
	}
}
