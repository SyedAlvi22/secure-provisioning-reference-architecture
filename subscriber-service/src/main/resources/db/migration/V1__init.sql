CREATE TABLE subscribers (
    id BIGSERIAL PRIMARY KEY,
    external_ref VARCHAR(64) NOT NULL UNIQUE,
    full_name VARCHAR(128) NOT NULL,
    email VARCHAR(128) NOT NULL,
    phone VARCHAR(32) NOT NULL,
    account_locked BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE audit_log (
    id BIGSERIAL PRIMARY KEY,
    actor VARCHAR(64) NOT NULL,
    action VARCHAR(64) NOT NULL,
    target VARCHAR(64) NOT NULL,
    event_ts TIMESTAMP WITH TIME ZONE NOT NULL,
    request_id VARCHAR(128) NOT NULL,
    outcome VARCHAR(32) NOT NULL
);

INSERT INTO subscribers (external_ref, full_name, email, phone, account_locked)
VALUES ('SUB-1000', 'Casey Demo', 'casey@example.test', '+1555000001', FALSE);
