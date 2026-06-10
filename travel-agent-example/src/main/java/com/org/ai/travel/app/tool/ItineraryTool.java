package com.org.ai.travel.app.tool;

import org.springframework.stereotype.Component;

import dev.langchain4j.agent.tool.Tool;
import io.micrometer.observation.annotation.Observed;

@Component
public class ItineraryTool {

	/**
     * This tool is available to {@link ItineraryTool}
     */
    @Tool
    @Observed
    public String createItinerary() {
    	// call external Api or Db
        return "Here is your complete Itinerary for selected days";
    }
}
