package com.easyride.app.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.easyride.app.entity.User;
import com.easyride.app.exception.ResourceNotFoundException;
import com.easyride.app.repository.UserRepository;

@Service
public class MyUserDetailService implements UserDetailsService {

	@Autowired
	private UserRepository userRepo;

	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		System.out.println("received username: "+username);
	User user=	userRepo.findByUsername(username)
				.orElseThrow(()->new ResourceNotFoundException("User Not Found"));
		
System.err.println(user.getPassword());
	

	return org.springframework.security.core.userdetails.User.builder()
	.username(user.getUsername())
	.password(user.getPassword()).build();
	
	
		
	}

}
