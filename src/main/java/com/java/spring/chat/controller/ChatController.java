package com.java.spring.chat.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.java.spring.chat.chatRomm.ChatMesage;
import com.java.spring.chat.service.MessageService;
import com.java.spring.chat.user.utils.ChatNoti;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ChatController {

	private final MessageService service;
	private final SimpMessagingTemplate template;
	
	@MessageMapping("/chat")
	public void processMessages(
			@Payload ChatMesage message
			) {
		var saveMessage = service.save(message);
		template.convertAndSendToUser(
				message.getReceiverId(), "/queue/messages", 
				ChatNoti.builder()
				.id(saveMessage.getId())
				.senderId(saveMessage.getSenderId())
				.recieverId(saveMessage.getReceiverId())
				.content(saveMessage.getContent())
				.build()
		);
	}
	
	@GetMapping("/messages/{senderId}/{recieverId}")
	public ResponseEntity<List<ChatMesage>> findChatMessages(
			@PathVariable String senderId,
			@PathVariable String recieverId
			) {
		
		return ResponseEntity.ok(service.findChatMessages(senderId, recieverId));
	}
	
}
