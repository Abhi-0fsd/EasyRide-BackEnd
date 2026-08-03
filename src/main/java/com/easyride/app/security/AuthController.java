package com.easyride.app.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.easyride.app.dto.LoginResponseDto;
import com.easyride.app.dto.RegisterDto;
import com.easyride.app.entity.Customer;
import com.easyride.app.entity.Role;
import com.easyride.app.entity.User;
import com.easyride.app.repository.CustomerRepository;
import com.easyride.app.repository.UserRepository;
import com.easyride.app.service.CustomerService;
import com.easyride.app.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

	@Autowired
	private UserService userService;
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private AuthenticationManager authManager;
	
	@Autowired
	private CustomerService customerService;
	
	@Autowired
	private CustomerRepository customerRepo;
	
	
	@PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto loginDto) {

		
      
            Authentication authentication =
            		authManager.authenticate(
                            new UsernamePasswordAuthenticationToken(
                            		loginDto.username(),
                            loginDto.password()));
            
            

            if(authentication.isAuthenticated())
            {
            	User user = userService.getUserByUsername(loginDto.username()).get();
            	Customer customer = customerService.getCustomerByUser(user).get();
            	String token =jwtService.generateToken(loginDto.username());
            	return ResponseEntity.ok(new LoginResponseDto(token,user.getUsername(), customer.getName(),user.getRole().toString()));
            }
            else
            {
            	return null;
            }
      
    }
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody RegisterDto registerDto)
	{
		
		
		Customer customer =new Customer();
		customer.setName(registerDto.getFullName());
		User user = new User();
		user.setUsername(registerDto.getEmail());
		user.setRole(Role.valueOf(registerDto.getRole()));
		user.setPassword(passwordEncoder.encode(registerDto.getPassword()));
		user=userService.saveUser(user);
		customer.setUser(user);
		customer.setPhone(registerDto.getPhone());
		customerRepo.save(customer);
		
		
		return ResponseEntity.status(HttpStatus.CREATED).body("User Saved Successfully");
	}
	
}
