
package com.easyride.app.service;

import java.util.List;
import java.util.Optional;

import com.easyride.app.entity.User;

public interface IUserService {

	User saveUser(User user);

	List<User> getAllUsers();

	User getUserById(Long id);

	void deleteUser(Long id);
}
