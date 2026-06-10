package com.org.ai.travel.app.service;

import org.springframework.stereotype.Service;

import com.org.ai.travel.app.agent.FlightAgent;
import com.org.ai.travel.app.agent.HotelAgent;
import com.org.ai.travel.app.agent.ItineraryAgent;

@Service
public class TravelOrchestratorService {

	private FlightAgent flightAgent;
	private HotelAgent hotelAgent;
	private ItineraryAgent itineraryAgent;

	public TravelOrchestratorService(FlightAgent flightAgent, HotelAgent hotelAgent, ItineraryAgent itineraryAgent) {
		this.flightAgent = flightAgent;
		this.hotelAgent = hotelAgent;
		this.itineraryAgent = itineraryAgent;
	}

	public String handleTravelRequest(String userQuery) {
		// 1. Call agents (each agent internally calls its API + formats with LLM)
		String flights = flightAgent.searchFlights(userQuery);
		String hotels = hotelAgent.searchHotels(userQuery);
		String itinerary = itineraryAgent.buildItinerary(userQuery);

		// 2. Merge raw results
		String combinedResults = "Flights:\n" + flights + "\n\nHotels:\n" + hotels + "\n\nItinerary:\n" + itinerary;

		// 3. Self‑correction loop (LLM validates and polishes)
		// return selfCorrectionLoop.validateAndCorrect(combinedResults);
		return combinedResults;
	}
}
