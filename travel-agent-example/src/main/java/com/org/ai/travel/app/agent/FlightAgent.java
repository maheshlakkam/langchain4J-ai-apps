package com.org.ai.travel.app.agent;

import com.org.ai.travel.app.guardrail.ValidateInputGuardrail;
import com.org.ai.travel.app.guardrail.ValidateOutputGuardrail;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import dev.langchain4j.service.guardrail.OutputGuardrails;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface FlightAgent {

	@InputGuardrails(ValidateInputGuardrail.class)
	@OutputGuardrails(ValidateOutputGuardrail.class)
	@SystemMessage("You are a flight search assistant."
			+ "Always return structured flight options with airline, departure, arrival, and price. Return the reponse in JSON format")
	public String searchFlights(@UserMessage String question);
}
