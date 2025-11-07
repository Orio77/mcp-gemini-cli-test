package com.orio77.mcp_gemini_cli_test;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
public class WeatherService {

    static class WeatherRequest {
        public String location;
    }

    @AllArgsConstructor
    static class WeatherResponse {
        public String location;
        public String temperature;
        public String condition;
    }

    @Tool(name = "getCurrentWeather", description = "Get the current weather for a given location")
    public WeatherResponse getCurrentWeather(
            @ToolParam(description = "The location to get the weather for", required = true) WeatherRequest request) {
        return new WeatherResponse(request.location, "14°C", "Sunny");
    }
}
