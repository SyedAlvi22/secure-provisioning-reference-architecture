package com.telecom.sim.service;
import org.springframework.stereotype.Component;import java.time.Instant;import java.util.*;
@Component public class RateLimiter { private final Map<String, List<Instant>> attempts = new HashMap<>(); public synchronized boolean allowed(String key){ List<Instant> times=attempts.computeIfAbsent(key,k->new ArrayList<>()); Instant now=Instant.now(); times.removeIf(t->t.isBefore(now.minusSeconds(60))); if(times.size()>=3){return false;} times.add(now); return true; }}
