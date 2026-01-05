package com.java.spring.chat.chatRomm;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document
@Builder
public class ChatMesage {

	@Id
	private String id;
	private String chatId;
	private String senderId;
	private String receiverId;
	private String content;
	private Long timestamp;
}
