package com.driver.service;

import com.driver.shared.dto.UserDto;
import java.util.List;

public interface UserService {
	UserDto createUser(UserDto user);
	UserDto getUserById(String userId) throws Exception;
	UserDto updateUser(String userId, UserDto user) throws Exception;
	void deleteUser(String userId) throws Exception;
	List<UserDto> getUsers();
	UserDto getUserByEmail(String email) throws Exception; // important
}
