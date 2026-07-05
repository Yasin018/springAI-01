package com.springAI_01;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
	
	private final ChatClient chatclient;
	
	public ChatController(ChatClient.Builder chatclient) {
		this.chatclient = chatclient.build();
	}

	@GetMapping
	public String findTopAthletes(@RequestParam String sport) {
		String query = "List of top 5 athletes in %s along with their acheivements. Show the details in a simple & proper readable format.";
		//passing param to the query and using usermessage so that it can send to prompt 
		var userMessage = new UserMessage(String.format(query, sport));
		
		//system message to put a barrier to our ai functionality
		var systemMessage = new SystemMessage("""
				Your primary function is to give information about sport personalities only. 
				If someone asks anything other than sports category, simply tell your functionality is limited to sports category only.
				""");
		
		//prompt allow us to send list of values with conditions so we use prompt
		Prompt prompt = new Prompt(List.of(systemMessage,userMessage));
		return chatclient.prompt(prompt)
				.call()
				.content();
	}
}
