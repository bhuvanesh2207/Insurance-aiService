package com.insurance.aiservice.agent;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.insurance.aiservice.prompt.TermInsuranceSystemPrompt;

@Component
public class HealthInsuranceTool {

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private ObjectMapper objectMapper;

    @Tool(
        name = "health_insurance_advisory_tool",
        description = """
        Regulated Term health Insurance Advisory Tool.

        Provides IRDAI-compliant, non-sales, risk-first term insurance guidance.
        Evaluates income protection needs, dependents, liabilities, and health risk.

        This tool does NOT:
        - Sell or bind policies
        - Fabricate claim ratios, premiums, or solvency data
        - Quote exact premiums without verified pricing engines

        Output is advisory, transparent, and user-protective.
        """
    )
    public Map<String, Object> getRecommendations(Map<String, Object> userInput) {

        try {
            // Serialize user input
            String userJson = objectMapper.writeValueAsString(userInput);

            // Invoke LLM with strict system prompt
            String llmResponse = chatClient.prompt()
                    .system(TermInsuranceSystemPrompt.SYSTEM_PROMPT)
                    .user(userJson)
                    .call()
                    .content()
                    .trim();

            // Strict JSON validation
            JsonNode root = objectMapper.readTree(llmResponse);

            if (!root.isObject()) {
                throw new IllegalStateException("Invalid JSON structure returned by LLM");
            }

            // Convert validated JSON into Map
            return objectMapper.convertValue(
                    root,
                    new TypeReference<Map<String, Object>>() {}
            );

        } catch (Exception e) {
            return Map.of(
                "error", "Unable to generate compliant term insurance recommendations",
                "reason", e.getMessage()
            );
        }
    }
}
