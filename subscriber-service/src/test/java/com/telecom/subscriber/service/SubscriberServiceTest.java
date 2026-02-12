package com.telecom.subscriber.service;

import com.telecom.subscriber.audit.AuditRepository;
import com.telecom.subscriber.domain.Subscriber;
import com.telecom.subscriber.repo.SubscriberRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class SubscriberServiceTest {

    @Test
    void updatesContactAndWritesAudit() {
        SubscriberRepository repository = mock(SubscriberRepository.class);
        AuditRepository auditRepository = mock(AuditRepository.class);
        SubscriberService service = new SubscriberService(repository, auditRepository);

        Subscriber existing = new Subscriber();
        existing.setExternalRef("SUB-1");
        existing.setEmail("old@example.test");
        existing.setPhone("+100");

        when(repository.findByExternalRef("SUB-1")).thenReturn(Optional.of(existing));
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        Subscriber updated = service.updateContact("SUB-1", "new@example.test", "+200", "agent", "req-1");

        assertThat(updated.getEmail()).isEqualTo("new@example.test");
        assertThat(updated.getPhone()).isEqualTo("+200");
        verify(auditRepository, times(1)).save(any());
    }
}
