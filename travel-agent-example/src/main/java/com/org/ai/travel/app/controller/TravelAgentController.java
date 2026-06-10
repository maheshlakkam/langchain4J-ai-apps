package com.org.ai.travel.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.org.ai.travel.app.service.TravelOrchestratorService;

@RestController
public class TravelAgentController {

	private final TravelOrchestratorService travelOrchestratorService;

	public TravelAgentController(TravelOrchestratorService travelOrchestratorService) {
		this.travelOrchestratorService = travelOrchestratorService;
	}

	@GetMapping("/trip/plan")
	public String assistant(
			@RequestParam(value = "message", defaultValue = "Plan travel trip to QQQ destination") String message) {
		return travelOrchestratorService.handleTravelRequest(message);
	}

}
