package com.org.ai.travel.app.tool;

import org.springframework.stereotype.Component;

import com.org.ai.travel.app.agent.FlightAgent;

import dev.langchain4j.agent.tool.Tool;
import io.micrometer.observation.annotation.Observed;

@Component
public class FlightSearchTool {

	/**
	 * This tool is available to {@link FlightAgent}
	 */
	@Tool
	@Observed
	public String searchFlightTool() {
		// call external Api or Db
		return "One Fights available for the selected destination and time."
				+ "ABC Airline departure time is 10.00AM and arrival time is 03.00PM. Price is 1000.00";
	}
}
