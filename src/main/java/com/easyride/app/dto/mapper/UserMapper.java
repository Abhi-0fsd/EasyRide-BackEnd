package com.easyride.app.dto.mapper;

import com.easyride.app.dto.UserDTO;
import com.easyride.app.entity.User;

public class UserMapper {

	// Entity -> DTO
	public static UserDTO toDTO(User user) {
		if (user == null) {
			return null;
		}

		UserDTO dto = new UserDTO();
		dto.setUserId(user.getUserId());
		dto.setUsername(user.getUsername());
		dto.setPassword(user.getPassword());
		dto.setRole(user.getRole());

		return dto;
	}

	// DTO -> Entity
	public static User toEntity(UserDTO dto) {
		if (dto == null) {
			return null;
		}

		User user = new User();
		user.setUserId(dto.getUserId());
		user.setUsername(dto.getUsername());
		user.setPassword(dto.getPassword());
		user.setRole(dto.getRole());

		return user;
	}
}
