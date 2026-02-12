package com.telecom.subscriber.service;

import com.telecom.subscriber.audit.AuditEvent;
import com.telecom.subscriber.audit.AuditRepository;
import com.telecom.subscriber.domain.Subscriber;
import com.telecom.subscriber.repo.SubscriberRepository;
import org.springframework.stereotype.Service;

@Service
public class SubscriberService {
    private final SubscriberRepository repository;
    private final AuditRepository auditRepository;

    public SubscriberService(SubscriberRepository repository, AuditRepository auditRepository) {
        this.repository = repository;
        this.auditRepository = auditRepository;
    }

    public Subscriber create(Subscriber subscriber, String actor, String requestId) {
        Subscriber saved = repository.save(subscriber);
        auditRepository.save(new AuditEvent(actor, "CREATE_SUBSCRIBER", saved.getExternalRef(), requestId, "ALLOW"));
        return saved;
    }

    public Subscriber get(String externalRef) {
        return repository.findByExternalRef(externalRef).orElseThrow();
    }

    public Subscriber updateContact(String externalRef, String email, String phone, String actor, String requestId) {
        Subscriber sub = get(externalRef);
        sub.setEmail(email);
        sub.setPhone(phone);
        Subscriber saved = repository.save(sub);
        auditRepository.save(new AuditEvent(actor, "UPDATE_CONTACT", externalRef, requestId, "ALLOW"));
        return saved;
    }
}
