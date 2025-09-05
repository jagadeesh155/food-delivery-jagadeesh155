package com.driver.ui.controller;

import com.driver.model.response.UserResponse;
import com.driver.service.UserService;
import com.driver.shared.dto.UserDto;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users/search")
public class AuthenticationController {

	@Autowired
	UserService userService;

	// Search user by email
	@GetMapping
	public UserResponse getUserByEmail(@RequestParam String email) throws Exception {
		UserDto user = userService.getUserByEmail(email);

		UserResponse returnValue = new UserResponse();
		BeanUtils.copyProperties(user, returnValue);

		return returnValue;
	}
}
