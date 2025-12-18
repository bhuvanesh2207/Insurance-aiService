package com.insurance.aiservice.agent;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.insurance.aiservice.prompt.TwoWheelerInsuranceSystemPrompt;

@Component
public class TwoWheelerInsuranceTool {

    @Autowired
    private ChatClient chatClient;

    @Autowired
    private ObjectMapper objectMapper;

    @Tool(
        name = "two_wheeler_insurance_advisory_tool",
        description = """
        Regulated Two-Wheeler Insurance Advisory Tool.

        Provides IRDAI-compliant, non-sales, risk-first guidance for
        bike and scooter insurance.

        This tool does NOT:
        - Sell or bind policies
        - Fabricate IDV, CSR, premiums, or coverage
        - Quote exact premiums without verified pricing engines

        Output is advisory, transparent, and user-protective.
        """
    )
    public Map<String, Object> getRecommendations(Map<String, Object> userInput) {

        try {
            // Serialize user input
            String userJson = objectMapper.writeValueAsString(userInput);

            // Call LLM with strict system prompt
            String llmResponse = chatClient.prompt()
                    .system(TwoWheelerInsuranceSystemPrompt.SYSTEM_PROMPT)
                    .user(userJson)
                    .call()
                    .content()
                    .trim();

            // Strict JSON validation
            JsonNode root = objectMapper.readTree(llmResponse);

            if (!root.isObject()) {
                throw new IllegalStateException("Invalid JSON structure returned by LLM");
            }

            // Convert validated JSON to Map
            return objectMapper.convertValue(
                    root,
                    new TypeReference<Map<String, Object>>() {}
            );

        } catch (Exception e) {
            return Map.of(
                "error", "Unable to generate compliant two-wheeler insurance recommendations",
                "reason", e.getMessage()
            );
        }
    }
}
