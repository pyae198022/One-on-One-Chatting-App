package com.java.spring.chat.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.java.spring.chat.chatRomm.ChatMesage;
import com.java.spring.chat.repo.ChatMessageRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MessageService {

	private final ChatMessageRepo messageRepo;
	private final ChatRoomService chatRoomService;
	
	public ChatMesage save(ChatMesage message) {
		var chatId = chatRoomService.getChatRoom(message.getSenderId(), message.getReceiverId(), true).orElseThrow();
		message.setChatId(chatId);
		messageRepo.save(message);
		
		return message;
		
	}
	
	public List<ChatMesage> findChatMessages(
			String senderId, String receiverId
			) {
		
		var chatId = chatRoomService.getChatRoom(senderId, receiverId, false);
		
		
		return chatId.map(messageRepo::findByChatId).orElse(new ArrayList<>());
	}
	
}
