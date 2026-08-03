package com.easyride.app.controller;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.easyride.app.entity.User;
import com.easyride.app.response.APIResponse;
import com.easyride.app.service.UserService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")

public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping
	public User saveUser(@RequestBody User user) {
		return userService.saveUser(user);
	}

	@GetMapping
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

	@GetMapping("/{id}")
	public ResponseEntity<APIResponse> getUserById(@PathVariable Long id) {

		return ResponseEntity
				.status(HttpStatus.FOUND)
				.body(new APIResponse("User Found", userService.getUserById(id)));

	}

	@PutMapping("/{id}")
	public ResponseEntity<APIResponse> updateUser(@PathVariable Long id, @RequestBody User user) {
		
		return ResponseEntity
				.status(HttpStatus.ACCEPTED)
				.body(new APIResponse("User Updated", userService.updateUser(id, user)));
	}

	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
		return "User Deleted Successfully";
	}
	

}