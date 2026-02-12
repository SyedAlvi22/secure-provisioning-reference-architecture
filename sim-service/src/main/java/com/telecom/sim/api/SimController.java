package com.telecom.sim.api;
import com.telecom.sim.domain.OtpChallenge;import com.telecom.sim.domain.SimToken;import com.telecom.sim.service.SimDomainService;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/sim") public class SimController { private final SimDomainService service; public SimController(SimDomainService s){service=s;}
@PostMapping("/issue") public SimToken issue(@RequestBody Map<String,String> body){ return service.issue(body.get("subscriberRef")); }
@PostMapping("/swap/request") public OtpChallenge request(@RequestBody Map<String,String> body){ return service.startSwap(body.get("subscriberRef")); }
@PostMapping("/swap/complete") public SimToken complete(@RequestBody Map<String,String> body,@RequestHeader("Idempotency-Key") String key){ return service.completeSwap(body.get("subscriberRef"), body.get("otpCode"), key); }}
