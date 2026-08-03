package com.easyride.app.dto;

import com.easyride.app.entity.Role;

import lombok.Data;

@Data
public class UserDTO {

	private Long userId;
	private String username;
	private String password;
	private Role role;
}
