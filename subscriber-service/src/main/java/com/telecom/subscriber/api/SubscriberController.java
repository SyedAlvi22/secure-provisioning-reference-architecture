package com.telecom.subscriber.api;

import com.telecom.subscriber.domain.Subscriber;
import com.telecom.subscriber.service.SubscriberService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/subscribers")
public class SubscriberController {
    private final SubscriberService service;

    public SubscriberController(SubscriberService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Subscriber create(@RequestBody CreateSubscriberRequest request, @RequestHeader("X-Request-Id") String requestId, Authentication auth) {
        Subscriber s = new Subscriber();
        s.setExternalRef(request.externalRef());
        s.setFullName(request.fullName());
        s.setEmail(request.email());
        s.setPhone(request.phone());
        s.setAccountLocked(false);
        return service.create(s, auth.getName(), requestId);
    }

    @GetMapping("/{externalRef}")
    public Subscriber get(@PathVariable String externalRef) { return service.get(externalRef); }

    @PutMapping("/{externalRef}/contact")
    public Subscriber updateContact(@PathVariable String externalRef, @RequestBody Map<String,String> body,
                                    @RequestHeader("X-Request-Id") String requestId, Authentication auth) {
        return service.updateContact(externalRef, body.get("email"), body.get("phone"), auth.getName(), requestId);
    }

    public record CreateSubscriberRequest(@NotBlank String externalRef, @NotBlank String fullName,
                                          @NotBlank String email, @NotBlank String phone) {}
}
