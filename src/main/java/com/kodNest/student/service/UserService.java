package com.kodNest.student.service;

import org.springframework.stereotype.Service;

import com.kodNest.student.entity.Role;
import com.kodNest.student.entity.User;
import com.kodNest.student.entity.UserRequest;
import com.kodNest.student.repository.UserRepository;

@Service
public class UserService {
	UserRepository userRepo;
	
	public UserService(UserRepository userRepo) {
		this.userRepo = userRepo;
	}
	
	public String authUser(UserRequest userReq) {
		User user = userRepo.findByName(userReq.getName()).orElse(null);
		
		if(user.getPassword().equals(userReq.getPassword())) {
			if(user.getRole() == Role.ADMIN) {
				return "Welcome Admin";
			}
			else {
				return "Welcome User";
			}
		}
		else {
			return "Invalid Credentials";
		}
	}
	
	
}
