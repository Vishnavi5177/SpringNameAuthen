package com.kodNest.student.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.kodNest.student.entity.UserRequest;
import com.kodNest.student.service.UserService;

@RestController
public class UserController {
	UserService userSer;
	
	public UserController(UserService userSer) {
		this.userSer = userSer;
	}
	
	@PostMapping("/login")
	public String login(@RequestBody UserRequest userReq) {
		return userSer.authUser(userReq);
	}
}
