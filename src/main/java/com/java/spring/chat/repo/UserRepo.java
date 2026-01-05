package com.java.spring.chat.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.java.spring.chat.user.Status;
import com.java.spring.chat.user.User;

public interface UserRepo extends MongoRepository<User, String>{

	List<User> findAllByStatus(Status online);

}
