package com.org.ai.travel.app.agent;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import reactor.core.publisher.Flux;

@AiService
public interface FlightStreamAgent {
	
	@SystemMessage("You are a flight search assistant."
			+ "Always return structured flight options with airline, departure, arrival, and price.")
	public Flux<String> searchFlights(@UserMessage String question);
}
