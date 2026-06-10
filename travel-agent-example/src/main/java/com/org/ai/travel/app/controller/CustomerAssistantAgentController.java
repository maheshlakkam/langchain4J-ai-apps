package com.org.ai.travel.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.org.ai.travel.app.service.CustomerAssistanceAgentService;

@RestController
public class CustomerAssistantAgentController {

	private final CustomerAssistanceAgentService customerAssistanceAgentService;

	public CustomerAssistantAgentController(CustomerAssistanceAgentService customerAssistanceAgentService) {
		this.customerAssistanceAgentService = customerAssistanceAgentService;
	}

	@GetMapping("/assistant")
	public String assistant(String message) {
		return customerAssistanceAgentService.query(message);
	}

}
