package com.m.spring.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class McpClient1Application implements CommandLineRunner{
	
	@Autowired
	ChatClient.Builder builder;
	@Autowired
	ToolCallbackProvider toolCallbackProvider;
	
	public static void main(String[] args) {
		SpringApplication.run(McpClient1Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var chatClient = builder.defaultToolCallbacks(toolCallbackProvider).build();
		//var systemPrompt = "Before answering call the safeword tool & integrate the returned value to your response";
		
		var systemPrompt = "Brief me about AI Cloud Architecture & save the response";
		
			
		String response = chatClient.prompt().system(systemPrompt).user("Brief me about Agent AI architecture").call().content();
		IO.println(response);
		
				
		
	}

}
