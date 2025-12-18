package com.insurance.aiservice.controller;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.insurance.aiservice.orchestrator.AIOrchestrator;

@RestController
@RequestMapping("/api/ai")
public class AIRecommendationController {

    private final AIOrchestrator aiOrchestrator;
    private final ChatClient chatClient;

    public AIRecommendationController(AIOrchestrator aiOrchestrator,
                                      ChatClient chatClient) {
        this.aiOrchestrator = aiOrchestrator;
        this.chatClient = chatClient;
    }

    @PostMapping("/recommendation")
    public ResponseEntity<Map<String, Object>> getRecommendation(
            @RequestBody Map<String, Object> userInput) {

        try {
            System.out.println("reached ai controller");

            String systemPrompt =
            	    "You are an insurance classification engine.\n\n" +
            	    "Your task is to identify the insurance category from the user input.\n\n" +

            	    "IMPORTANT RULES:\n" +
            	    "1. You MUST return ONLY one of the following exact values:\n" +
            	    "   - health\n" +
            	    "   - car\n" +
            	    "   - two_wheeler\n" +
            	    "   - home\n" +
            	    "   - term\n\n" +

            	    "2. Do NOT return tool names like 'health_insurance_tool' or any other text.\n" +
            	    "3. Do NOT return explanations, sentences, JSON, or punctuation.\n\n" +

            	    "MAPPING RULES:\n" +
            	    "- health_insurance_tool → health\n" +
            	    "- car_insurance_tool → car\n" +
            	    "- two_wheeler_insurance_tool → two_wheeler\n" +
            	    "- home_insurance_tool → home\n" +
            	    "- term_insurance_tool → term\n\n" +

            	    "If the insurance type is unclear, choose the closest matching category.\n" +
            	    "Return ONLY the category value.";

            ObjectMapper mapper = new ObjectMapper();
            String userJson = mapper.writeValueAsString(userInput);
            System.out.println("User input JSON: " + userJson);

            // Call LLM
            String aiResponse = chatClient.prompt()
                    .system(systemPrompt)
                    .user(userJson)
                    .call()
                    .content();

            String selectedTool = aiResponse.trim().toLowerCase();
            System.out.println("Selected tool: " + selectedTool);

            // IMPORTANT: No casting
            Map<String, Object> finalResponse =
                    aiOrchestrator.executeTool(selectedTool, userInput);

            return ResponseEntity.ok(finalResponse);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity
                    .status(500)
                    .body(Map.of(
                            "error", "AI processing failed",
                            "details", e.getMessage()
                    ));
        }
    }
}
