package com.telecom.risk.service;
import org.junit.jupiter.api.Test; import static org.assertj.core.api.Assertions.assertThat;
class RiskServiceTest { @Test void deniesSuspiciousSubscriber(){ RiskService svc=new RiskService(); assertThat(svc.evaluate("SUB-999","SIM_SWAP").get("decision")).isEqualTo("DENY"); }}
