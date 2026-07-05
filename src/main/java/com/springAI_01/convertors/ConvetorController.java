package com.springAI_01.convertors;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.converter.ListOutputConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConvetorController {
	
	private final ChatClient chatClient;
	
	public ConvetorController(ChatClient.Builder chatClientBuilder) {
		this.chatClient = chatClientBuilder.build();
	}
	
//	@GetMapping("/convertor/{name}")
//	public List<String> findPersonalityAcheivements(@PathVariable String name) {
//		
//		//without this output in chrome is not formatted, like a paragraph
//		//use converters to format
//		ListOutputConverter converter = new ListOutputConverter();
//		
//		String message = """
//					List of 5 most popular personalities in {sport} with key as their name and value as their achievements .
//					{format}
//				""";
//		PromptTemplate template = new PromptTemplate(message);
//		
//		Prompt prompt = template.create(Map.of("sport",name,"format",converter.getFormat()));
//		
//		ChatResponse response = chatClient.prompt(prompt)
//											.call()
//											.chatResponse();
//		return converter.convert(response.getResult().getOutput().getText());
//		
//		
//	}
	
	@GetMapping("/convertor/{name}")
	public Player findPersonalityAcheivements(@PathVariable String name) {
		
		//without this output in chrome is not formatted, like a paragraph
		//use converters to format
		BeanOutputConverter<Player> converter = new BeanOutputConverter<Player>(Player.class);
		
		String message = """
					Generate a list of career achievements for the sportsperson {sport}.
					Include the Player as the key and achievements as the value for the player.
					{format}
				""";
		PromptTemplate template = new PromptTemplate(message);
		
		Prompt prompt = template.create(Map.of("sport",name,"format",converter.getFormat()));
		
//		ChatResponse response = chatClient.prompt(prompt)
//											.call()
//											.chatResponse();
//		return converter.convert(response.getResult().getOutput().getText());
		
		return converter.convert(chatClient.prompt(prompt)
				.call()
				.content());
		
		
	}
}
