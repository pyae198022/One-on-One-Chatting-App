package com.java.spring.chat.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.java.spring.chat.repo.UserRepo;
import com.java.spring.chat.user.Status;
import com.java.spring.chat.user.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepo userRepo;
	
	public void saveUser(User user) {
		user.setStatus(Status.ONLINE);
		userRepo.save(user);
	}
	
	public void disconnect(User user) {
		var storedUser = userRepo.findById(user.getNickName()).orElse(null);
		
		if(storedUser != null) {
			storedUser.setStatus(Status.OFFLINE);
			userRepo.save(storedUser);
		}
	}
	
	public List<User> findConnectedUsers() {
		
		
		return userRepo.findAllByStatus(Status.ONLINE);
	}
	
}
