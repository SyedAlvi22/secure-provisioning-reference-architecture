package com.telecom.risk.service; import org.springframework.stereotype.Service; import java.util.Map;
@Service public class RiskService { public Map<String,String> evaluate(String subscriberRef,String operation){ if(subscriberRef.endsWith("999")){ return Map.of("decision","DENY","reason","suspicious_pattern"); } return Map.of("decision","ALLOW","reason","low_risk"); }}
