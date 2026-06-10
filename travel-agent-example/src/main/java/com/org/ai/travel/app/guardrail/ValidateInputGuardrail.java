package com.org.ai.travel.app.guardrail;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.guardrail.InputGuardrail;
import dev.langchain4j.guardrail.InputGuardrailResult;

public class ValidateInputGuardrail implements InputGuardrail {

	private static final Logger log = LoggerFactory.getLogger(ValidateInputGuardrail.class);
	private final List<String> FORBIDDEN_WORDS = Arrays.asList("damn", "hell", "badword");

	public InputGuardrailResult validate(UserMessage userMessage) {
		String text = userMessage.singleText().toLowerCase();
		log.info("User text:{]", text);
		for (String str : FORBIDDEN_WORDS) {
			if (text.contains(str)) {
				log.warn("input Guardrail failed: forbidden word detected:{}", str);
				return failure("Your message contains forbidden language. Please rephrase.");
			}
		}
		return success();
	}

}
