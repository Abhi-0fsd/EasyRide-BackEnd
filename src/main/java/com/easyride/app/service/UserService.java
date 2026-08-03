package com.easyride.app.service;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.easyride.app.entity.User;
import com.easyride.app.exception.ResourceNotFoundException;
import com.easyride.app.exception.UserAlreadyExistsException;
import com.easyride.app.repository.UserRepository;

@Service
public class UserService implements IUserService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public User saveUser(User user) {

		userRepository.findByUsername(user.getUsername()).ifPresent(u -> {
			throw new UserAlreadyExistsException("Username:" + u.getUsername() + " already exists");
		});

		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User getUserById(Long id) {
		return userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User Not Found"));
	}

	@Override
	public void deleteUser(Long id) {
		getUserById(id);
		userRepository.deleteById(id);
	}

	public User updateUser(Long id, User user) {
		
		User exUser = getUserById(id);
	
			exUser.setUsername(user.getUsername());
			exUser.setPassword(passwordEncoder.encode(user.getPassword()));
			exUser.setRole(user.getRole());
		
		return userRepository.save(exUser);
	}
	
	public Optional<User> getUserByUsername(String username)
	{
		return userRepository.findByUsername(username);
	}
}
