package com.org.ai.travel.app.agent;

import com.org.ai.travel.app.guardrail.ValidateInputGuardrail;
import com.org.ai.travel.app.guardrail.ValidateOutputGuardrail;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import dev.langchain4j.service.guardrail.OutputGuardrails;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface ItineraryAgent {

	@InputGuardrails(ValidateInputGuardrail.class)
	@OutputGuardrails(ValidateOutputGuardrail.class)
	@SystemMessage("""
			    You are a travel itinerary planner.
			    Always return a day-by-day itinerary with activities, timings, and recommendations.
			""")
	String buildItinerary(@UserMessage String question);

}
