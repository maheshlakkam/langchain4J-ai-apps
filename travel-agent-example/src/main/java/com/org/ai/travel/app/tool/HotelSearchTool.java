package com.org.ai.travel.app.tool;

import org.springframework.stereotype.Component;

import dev.langchain4j.agent.tool.Tool;
import io.micrometer.observation.annotation.Observed;

@Component
public class HotelSearchTool {

	/**
     * This tool is available to {@link HotelSearchTool}
     */
    @Tool
    @Observed
    public String searchHotels() {
    	// call external Api or Db
        return "Start hotel, AAAA location, rating is 5 and price is 12345.00";
    }
}
