package com.org.ai.travel.app.tool;

import java.time.LocalTime;

import org.springframework.stereotype.Component;

import dev.langchain4j.agent.tool.Tool;
import io.micrometer.observation.annotation.Observed;

@Component
public class CustomerAssistantTools {

    /**
     * This tool is available to {@link Assistant}
     */
    @Tool
    @Observed
    public String currentTime() {
        return LocalTime.now().toString();
    }
}