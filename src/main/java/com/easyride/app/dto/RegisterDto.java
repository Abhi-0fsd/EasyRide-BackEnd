package com.easyride.app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

@AllArgsConstructor
@NoArgsConstructor
public class RegisterDto {
	
	private String fullName;
	private String email;
	private String phone;
	private String password;
	private String role;
	

}
