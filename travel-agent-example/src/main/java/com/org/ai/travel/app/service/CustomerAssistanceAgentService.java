package com.org.ai.travel.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.org.ai.travel.app.agent.CustomerAssistantAgent;


@Service
public class CustomerAssistanceAgentService {

	@Autowired
	CustomerAssistantAgent customerAssistanceAgent;

	public String query(String message) {
		return customerAssistanceAgent.query(message);
	}
}
