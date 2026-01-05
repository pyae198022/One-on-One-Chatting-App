package com.java.spring.chat.repo;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.java.spring.chat.chatRomm.ChatRoom;

public interface ChatRoomRepo extends MongoRepository<ChatRoom, String>{

	Optional<ChatRoom> findBySenderIdAndReceiverId(String senderId, String receiverId);

}
