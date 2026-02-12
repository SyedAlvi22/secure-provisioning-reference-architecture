package com.telecom.subscriber.audit;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "audit_log")
public class AuditEvent {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String actor;
    private String action;
    private String target;
    @Column(name = "request_id")
    private String requestId;
    private String outcome;
    @Column(name = "event_ts")
    private Instant timestamp;

    public AuditEvent() {}
    public AuditEvent(String actor, String action, String target, String requestId, String outcome) {
        this.actor = actor; this.action = action; this.target = target; this.requestId = requestId; this.outcome = outcome; this.timestamp = Instant.now();
    }
}
