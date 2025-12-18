package com.insurance.aiservice.agent;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.insurance.aiservice.prompt.CarInsuranceSystemPrompt;

@Component
public class CarInsuranceTool {

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private ObjectMapper objectMapper;

    @Tool(
        name = "car_insurance_advisory_tool",
        description = """
        Regulated Car Insurance Advisory Tool.

        Provides legally compliant, non-sales, risk-first car insurance guidance
        under IRDAI-aligned principles.

        This tool does NOT:
        - Sell insurance
        - Bind coverage
        - Quote exact premiums without verified pricing engines

        Output is advisory, transparent, and user-protective.
        """
    )
    public Map<String, Object> getRecommendations(Map<String, Object> userInput) {

        try {
            // Serialize user input
            String userJson = objectMapper.writeValueAsString(userInput);

            // Call LLM
            String llmResponse = chatClient.prompt()
                    .system(CarInsuranceSystemPrompt.SYSTEM_PROMPT)
                    .user(userJson)
                    .call()
                    .content()
                    .trim();

            // Parse JSON
            JsonNode root = objectMapper.readTree(llmResponse);

            if (!root.isObject()) {
                throw new IllegalStateException("Invalid JSON structure returned by LLM");
            }

            // Convert to Map
            return objectMapper.convertValue(
                    root,
                    new TypeReference<Map<String, Object>>() {}
            );

        } catch (Exception e) {
            return Map.of(
                "error", "Unable to generate compliant car insurance recommendations",
                "reason", e.getMessage()
            );
        }
    }
}
