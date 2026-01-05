package com.java.spring.chat.repo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.java.spring.chat.chatRomm.ChatMesage;

public interface ChatMessageRepo extends MongoRepository<ChatMesage, String>{

	List<ChatMesage> findByChatId(String s);
}
