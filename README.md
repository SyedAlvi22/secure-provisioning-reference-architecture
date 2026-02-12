# Secure Provisioning Reference Architecture (Public Demo)

Carrier-agnostic Spring Boot microservice reference for subscriber lifecycle workflows with fraud-resistant controls, least-privilege auth, idempotent high-risk operations, and append-only audit logging.

## Services

- `subscriber-service` (port 8081): create/get subscriber, update contact details, account lock flag.
- `line-service` (port 8082): create line, activate/suspend/resume line, activation idempotency.
- `sim-service` (port 8083): issue SIM/eSIM token, SIM swap with rate limit + OTP step-up + account lock + risk gate + idempotency.
- `risk-gate-service` (port 8084): risk decision endpoint used before SIM swap completion.
- `api-gateway` (port 8080): Spring Cloud Gateway routing `/api/*` to back-end services.

## Architecture

```mermaid
flowchart LR
    C[Client / OSS/BSS Agent] --> G[API Gateway]
    G --> S1[subscriber-service]
    G --> S2[line-service]
    G --> S3[sim-service]
    S3 --> S4[risk-gate-service]
    S3 --> S1

    S1 --> P[(PostgreSQL)]
    S2 --> P
    S3 --> P

    S1 --> A[(audit_log)]
    S2 --> A
    S3 --> A
```

## Security controls

- JWT role-based authorization (`AGENT`, `SUPERVISOR`, `SYSTEM`) with least-privilege endpoint policies.
- Step-up verification for SIM swap via OTP challenge (demo synthetic code).
- Rate limiting for SIM swap request endpoint.
- Account lock enforcement blocks SIM swap completion.
- Idempotency keys on line activation and SIM swap completion.
- Append-only audit log table for actor/action/target/timestamp/request-id/outcome.

## Run locally

```bash
docker compose up --build
```

## Test

```bash
mvn test
```

## Example JWTs (demo only)

Use the shared HMAC secret in code to generate your own tokens if needed.

## Example scenarios

### 1) Activation flow

```bash
curl -X POST http://localhost:8080/api/lines \
  -H 'Authorization: Bearer <agent-token>' \
  -H 'Content-Type: application/json' \
  -d '{"lineRef":"LINE-2001","subscriberRef":"SUB-1000"}'

curl -X POST http://localhost:8080/api/lines/LINE-2001/activate \
  -H 'Authorization: Bearer <agent-token>' \
  -H 'Idempotency-Key: idem-activate-1'
```

### 2) SIM swap blocked (risk/account lock)

```bash
curl -X POST http://localhost:8080/api/sim/swap/request \
  -H 'Authorization: Bearer <supervisor-token>' \
  -H 'Content-Type: application/json' \
  -d '{"subscriberRef":"SUB-999"}'

curl -X POST http://localhost:8080/api/sim/swap/complete \
  -H 'Authorization: Bearer <supervisor-token>' \
  -H 'Idempotency-Key: idem-swap-1' \
  -H 'Content-Type: application/json' \
  -d '{"subscriberRef":"SUB-999","otpCode":"123456"}'
```

### 3) Account lock scenario

Set `accountLocked=true` in subscriber data then retry swap complete; service returns lock error.

## OpenAPI

- Subscriber: `http://localhost:8081/swagger-ui/index.html`
- Line: `http://localhost:8082/swagger-ui/index.html`
- SIM: `http://localhost:8083/swagger-ui/index.html`
- Risk Gate: `http://localhost:8084/swagger-ui/index.html`

## Synthetic seed data

- Subscriber: `SUB-1000`
- Line: `LINE-1000`
- SIM token: `SIM-SEED-1000`
