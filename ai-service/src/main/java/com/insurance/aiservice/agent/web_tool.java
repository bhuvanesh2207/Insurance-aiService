//package com.insurance.aiservice.agent;
//
//
//
//import java.util.Map;
//
//import org.springframework.ai.tool.annotation.Tool;
//import org.springframework.stereotype.Component;
//
//@Component
//public class web_tool {
//
//    @Tool(
//        name = "web_search_tool",
//        description = """
//            Tool to fetch real-time insurance data from official sources.
//
//            Inputs (Map):
//            - insurerName
//            - policyName
//            - insuranceType (bike, car, health, home, term)
//            - location (city/state) if relevant
//
//            Outputs (Map/JSON):
//            - premium: base, add-on, GST, total
//            - IDV / Sum Insured
//            - Claim Settlement Ratio (CSR)
//            - Network garages / hospitals
//            - Policy document URL
//            - Policy webpage URL
//            - Buy online URL
//        """
//    )
//    public Map<String, Object> fetchLiveData(Map<String, Object> request) {
//        // TODO: Implement real API or scraping calls
//        // Returning placeholder values for now
//        return Map.of(
//            "base_premium", "₹[BASE_PREMIUM]",
//            "add_on_premium", "₹[ADD_ON_PREMIUM]",
//            "gst_18_percent", "₹[GST]",
//            "total_annual_premium", "₹[TOTAL_PREMIUM]",
//            "idv_min", "[IDV_MIN]",
//            "idv_max", "[IDV_MAX]",
//            "claim_settlement_ratio", "[LATEST_CSR_PERCENT]",
//            "network_total", "[Total Garages/Hospitals]",
//            "network_local", "[In User City]",
//            "policy_document_url", "[POLICY_DOC_URL]",
//            "policy_webpage_url", "[POLICY_WEBPAGE_URL]",
//            "buy_online_url", "[BUY_ONLINE_URL]"
//        );
//    }
//}
