package com.insurance.aiservice.orchestrator;


import java.util.Map;

import org.springframework.stereotype.Service;

import com.insurance.aiservice.agent.CarInsuranceTool;
import com.insurance.aiservice.agent.HealthInsuranceTool;
import com.insurance.aiservice.agent.HomeInsuranceTool;
import com.insurance.aiservice.agent.TermInsuranceTool;
import com.insurance.aiservice.agent.TwoWheelerInsuranceTool;

@Service
public class AIOrchestrator {

    private final HealthInsuranceTool healthInsuranceTool;
    private final CarInsuranceTool carInsuranceTool;
    private final TwoWheelerInsuranceTool twoWheelerInsuranceTool;
    private final HomeInsuranceTool homeInsuranceTool;
    private final TermInsuranceTool termInsuranceTool;

   

    public AIOrchestrator(HealthInsuranceTool healthInsuranceTool, CarInsuranceTool carInsuranceTool,
			TwoWheelerInsuranceTool twoWheelerInsuranceTool, HomeInsuranceTool homeInsuranceTool,
		TermInsuranceTool termInsuranceTool) {
		super();
		this.healthInsuranceTool = healthInsuranceTool;
		this.carInsuranceTool = carInsuranceTool;
		this.twoWheelerInsuranceTool = twoWheelerInsuranceTool;
		this.homeInsuranceTool = homeInsuranceTool;
		this.termInsuranceTool = termInsuranceTool;
	}

	// Step 1: LLM selects the tool
    public String selectTool(Map<String, Object> userInput) {
        // Example logic (replace with LLM call)
        String type = (String) userInput.getOrDefault("insurance_type", "health");
        if (type.equalsIgnoreCase("health")) return "health";
        if (type.equalsIgnoreCase("car")) return "car";
        if (type.equalsIgnoreCase("two_wheeler")) return "two_wheeler";
        if (type.equalsIgnoreCase("home")) return "home";
        if (type.equalsIgnoreCase("term")) return "term";
        return "health"; // default
    }

    // Step 2: Execute the selected tool
    public Map<String, Object> executeTool(String selectedTool, Map<String, Object> userInput) {
        switch (selectedTool) {
            case "health":
                return healthInsuranceTool.getRecommendations(userInput);
            case "car":
                return carInsuranceTool.getRecommendations(userInput);
            case "two_wheeler":
                return twoWheelerInsuranceTool.getRecommendations(userInput);
            case "home":
            	 return homeInsuranceTool.getRecommendations(userInput);
            case "term":
            	return termInsuranceTool.getRecommendations(userInput);
            default:
                throw new IllegalArgumentException("Invalid tool selected: " + selectedTool);
        }
    }

    
}
