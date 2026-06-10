package com.org.ai.travel.app.agent;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import reactor.core.publisher.Flux;

@AiService
public interface HotelStreamAgent {

	@SystemMessage("""
			    You are a hotel booking assistant.
			    Always return structured hotel options with name, location, rating, and price.
			    Return the reponse in JSON format
			""")
	Flux<String> searchHotels(@UserMessage String question);
}
