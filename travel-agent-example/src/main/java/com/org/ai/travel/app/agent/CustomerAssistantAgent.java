package com.org.ai.travel.app.agent;

import org.springframework.stereotype.Component;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

@Component
public interface CustomerAssistantAgent {

	@SystemMessage("You are a Customer Assistant")
	public String query(@UserMessage String question);
}
