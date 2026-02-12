package com.telecom.sim.client;
import org.springframework.beans.factory.annotation.Value;import org.springframework.stereotype.Component;import org.springframework.web.client.RestTemplate;import java.util.Map;
@Component public class SubscriberClient { private final RestTemplate restTemplate=new RestTemplate(); @Value("${subscriber.url:http://localhost:8081}") String subscriberUrl; public boolean isAccountLocked(String subRef){ Map body=restTemplate.getForObject(subscriberUrl+"/subscribers/"+subRef, Map.class); return Boolean.TRUE.equals(body.get("accountLocked")); } }
