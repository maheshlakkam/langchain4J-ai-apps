package com.org.ai.travel.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.model.chat.listener.ChatModelListener;
import static org.springframework.beans.factory.config.ConfigurableBeanFactory.SCOPE_PROTOTYPE;

@Configuration
public class AgentModelConfig {
	/**
	 * This chat memory will be used by {@link Assistant} and
	 * {@link StreamingAssistant}
	 * 
	 */
	@Bean
	@Scope(SCOPE_PROTOTYPE)
	ChatMemory chatMemory() {
		return MessageWindowChatMemory.withMaxMessages(10);
	}

	/**
	 * This listener will be injected into every {@link ChatModel} and
	 * {@link StreamingChatModel} bean found in the application context. It will
	 * listen for {@link ChatModel} in the {@link ChatModelController} as well as
	 * {@link Assistant} and {@link StreamingAssistant}.
	 */
	@Bean
	ChatModelListener chatModelListener() {
		return new MyChatModelListener();
	}
}
