package com.driver.ui.controller;

import com.driver.model.request.UserDetailsRequestModel;
import com.driver.model.response.UserResponse;
import com.driver.service.UserService;
import com.driver.shared.dto.UserDto;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	UserService userService;

	// Create user
	@PostMapping
	public UserResponse createUser(@RequestBody UserDetailsRequestModel userDetails) {
		UserDto userDto = new UserDto();
		BeanUtils.copyProperties(userDetails, userDto);

		UserDto createdUser = userService.createUser(userDto);

		UserResponse returnValue = new UserResponse();
		BeanUtils.copyProperties(createdUser, returnValue);

		return returnValue;
	}

	// Get user by ID
	@GetMapping("/{userId}")
	public UserResponse getUser(@PathVariable String userId) throws Exception {
		UserDto user = userService.getUserById(userId);

		UserResponse returnValue = new UserResponse();
		BeanUtils.copyProperties(user, returnValue);

		return returnValue;
	}

	// Update user
	@PutMapping("/{userId}")
	public UserResponse updateUser(@PathVariable String userId,
								   @RequestBody UserDetailsRequestModel userDetails) throws Exception {
		UserDto userDto = new UserDto();
		BeanUtils.copyProperties(userDetails, userDto);

		UserDto updatedUser = userService.updateUser(userId, userDto);

		UserResponse returnValue = new UserResponse();
		BeanUtils.copyProperties(updatedUser, returnValue);

		return returnValue;
	}

	// Delete user
	@DeleteMapping("/{userId}")
	public String deleteUser(@PathVariable String userId) throws Exception {
		userService.deleteUser(userId);
		return "User with id " + userId + " deleted successfully.";
	}

	// Get all users
	@GetMapping
	public List<UserResponse> getUsers() {
		return userService.getUsers()
				.stream()
				.map(user -> {
					UserResponse response = new UserResponse();
					BeanUtils.copyProperties(user, response);
					return response;
				})
				.collect(Collectors.toList());
	}
}
