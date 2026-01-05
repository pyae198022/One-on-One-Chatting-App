package com.java.spring.chat.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.java.spring.chat.chatRomm.ChatRoom;
import com.java.spring.chat.repo.ChatRoomRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatRoomService {

	private final ChatRoomRepo chatroomRepo;

	public Optional<String> getChatRoom(String senderId, String receiverId, boolean createIfNotExist) {

		return chatroomRepo.findBySenderIdAndReceiverId(senderId, receiverId)
				.map(ChatRoom::getChatId)
				.or(() -> {
						if (createIfNotExist) {
							var chatId = createChatId(senderId, receiverId);
							return Optional.of(chatId);
						}
						return Optional.empty();
		});
	}

	private String createChatId(String senderId, String receiverId) {
		
		var chatId = String.format("%s_%s", senderId, receiverId);
		var senderRecipient = ChatRoom.builder()
				.chatId(chatId)
				.senderId(senderId)
				.receiverId(receiverId)
				.build();
		
		var recipientSender = ChatRoom.builder()
				.chatId(chatId)
				.senderId(receiverId)
				.receiverId(senderId)
				.build();
		
		chatroomRepo.save(senderRecipient);
		chatroomRepo.save(recipientSender);
		return chatId;
	}
}
