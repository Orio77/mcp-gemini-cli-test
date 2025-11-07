package com.orio77.mcp_gemini_cli_test;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class McpGeminiCliTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpGeminiCliTestApplication.class, args);
	}

	@Bean
	ToolCallbackProvider weatherTools(WeatherService weatherService) {
		return MethodToolCallbackProvider.builder().toolObjects(weatherService).build();
	}

}
