package com.java.spring.chat.user;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document
public class User {

	@Id
	private String nickName;
	private String fullName;
	private Status status;
}
