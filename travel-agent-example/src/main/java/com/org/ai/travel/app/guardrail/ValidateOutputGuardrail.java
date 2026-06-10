package com.org.ai.travel.app.guardrail;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.guardrail.OutputGuardrail;
import dev.langchain4j.guardrail.OutputGuardrailResult;

public class ValidateOutputGuardrail implements OutputGuardrail {

	private static final Logger log = LoggerFactory.getLogger(ValidateOutputGuardrail.class);
	private final ObjectMapper objectMapper = new ObjectMapper();

	public OutputGuardrailResult validate(AiMessage aiMessage) {
		String aiResponse = aiMessage.text();
		log.info("LLM output is :{]", aiResponse);
		try {
			JsonNode rootNode = objectMapper.readTree(aiResponse);
			// Check if it's a JSON object
			if (!rootNode.isObject()) {
				log.warn("Output guardrail failed: Output is not a JSON object.");
				return failure("Output is not a valid JSON object.");
			}
			// Check for required fields (ex: price, currency...)
			if (!rootNode.has("price") ) {
				log.warn("Output guardrail failed: Missing required JSON fields (symbol, price, currency).");
				return failure("Output JSON is missing required fields (price, currency).");
			}
			log.info("ValidateOutputGuardrail passed: Valid JSON output with required fields.");
			return success();

		} catch (IOException e) {
			log.warn("Output guardrail failed: Output is not valid JSON.", e);
			return failure("Output is not valid JSON. Please ensure the response is strictly JSON.");
		}
	}
}
