package com.telecom.sim.client;
import org.springframework.beans.factory.annotation.Value;import org.springframework.http.ResponseEntity;import org.springframework.stereotype.Component;import org.springframework.web.client.RestTemplate;import java.util.Map;
@Component public class RiskGateClient { private final RestTemplate restTemplate=new RestTemplate(); @Value("${risk.url:http://localhost:8084}") String riskUrl;
public boolean allow(String subscriberRef){ ResponseEntity<Map> response=restTemplate.postForEntity(riskUrl+"/risk/evaluate", Map.of("subscriberRef", subscriberRef, "operation","SIM_SWAP"), Map.class); return "ALLOW".equals(response.getBody().get("decision")); }
}
