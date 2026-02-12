package com.telecom.sim.service;
import org.junit.jupiter.api.Test; import static org.assertj.core.api.Assertions.assertThat;
class RateLimiterTest { @Test void allowsOnlyThreePerMinute(){ RateLimiter r=new RateLimiter(); assertThat(r.allowed("s")).isTrue(); assertThat(r.allowed("s")).isTrue(); assertThat(r.allowed("s")).isTrue(); assertThat(r.allowed("s")).isFalse(); }}
