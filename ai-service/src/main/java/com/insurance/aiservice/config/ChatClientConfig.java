package com.insurance.aiservice.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;

@Configuration
public class ChatClientConfig  {

	@Bean
	public ChatClient aiChatClient(OllamaChatModel model) {
		return ChatClient.builder(model).build();
	}
	
	 @Bean
	    public ObjectMapper objectMapper() {
	        return JsonMapper.builder()
	                .findAndAddModules()
	                .build();
	    }

}
