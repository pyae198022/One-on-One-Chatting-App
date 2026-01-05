package com.java.spring.chat.user.utils;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatNoti {

	private String id;
	private String senderId;
	private String recieverId;
	private String content;
}
