CREATE TABLE wallet
(
    id          UUID PRIMARY KEY,
    user_id     UUID        NOT NULL,
    status      VARCHAR(30) NOT NULL,
    created_at  TIMESTAMPTZ NOT NULL
);


CREATE TABLE ledger_account
(
    id              UUID PRIMARY KEY,
    wallet_id       UUID        NOT NULL,
    account_type    VARCHAR(30) NOT NULL,
    currency        VARCHAR(3)  NOT NULL,
    balance_minor   BIGINT      NOT NULL DEFAULT 0,
    created_at      TIMESTAMPTZ NOT NULL,

    CONSTRAINT fk_ledger_account_wallet
        FOREIGN KEY (wallet_id)
            REFERENCES wallet (id),

    CONSTRAINT uq_ledger_account_wallet_currency
        UNIQUE (wallet_id, currency),

    CONSTRAINT chk_ledger_account_balance
        CHECK (balance_minor >= 0)
);


CREATE TABLE transfer
(
    id                      UUID PRIMARY KEY,
    source_wallet_id        UUID        NOT NULL,
    destination_wallet_id   UUID        NOT NULL,
    amount_minor            BIGINT      NOT NULL,
    currency                VARCHAR(3)  NOT NULL,
    status                  VARCHAR(30) NOT NULL,
    created_at              TIMESTAMPTZ NOT NULL,
    completed_at            TIMESTAMPTZ,

    CONSTRAINT fk_transfer_source_wallet
        FOREIGN KEY (source_wallet_id)
            REFERENCES wallet (id),

    CONSTRAINT fk_transfer_destination_wallet
        FOREIGN KEY (destination_wallet_id)
            REFERENCES wallet (id),

    CONSTRAINT chk_transfer_amount
        CHECK (amount_minor > 0),

    CONSTRAINT chk_transfer_different_wallet
        CHECK (
            source_wallet_id
                <>
            destination_wallet_id
            )
);


CREATE TABLE ledger_transaction
(
    id              UUID PRIMARY KEY,
    reference_type  VARCHAR(50) NOT NULL,
    reference_id    UUID        NOT NULL,
    status          VARCHAR(30) NOT NULL,
    created_at      TIMESTAMPTZ NOT NULL,

    CONSTRAINT uq_ledger_transaction_reference
        UNIQUE (
                reference_type,
                reference_id
            )
);


CREATE TABLE ledger_entry
(
    id                      UUID PRIMARY KEY,
    ledger_transaction_id   UUID        NOT NULL,
    account_id              UUID        NOT NULL,
    direction               VARCHAR(10) NOT NULL,
    amount_minor            BIGINT      NOT NULL,
    currency                VARCHAR(3)  NOT NULL,
    created_at              TIMESTAMPTZ NOT NULL,

    CONSTRAINT fk_ledger_entry_transaction
        FOREIGN KEY (ledger_transaction_id)
            REFERENCES ledger_transaction (id),

    CONSTRAINT fk_ledger_entry_account
        FOREIGN KEY (account_id)
            REFERENCES ledger_account (id),

    CONSTRAINT chk_ledger_entry_amount
        CHECK (amount_minor > 0),

    CONSTRAINT chk_ledger_entry_direction
        CHECK (
            direction IN (
                          'DEBIT',
                          'CREDIT'
                )
            )
);


CREATE INDEX idx_ledger_entry_account
    ON ledger_entry (account_id);


CREATE INDEX idx_ledger_entry_transaction
    ON ledger_entry (ledger_transaction_id);


CREATE INDEX idx_transfer_source_wallet
    ON transfer (source_wallet_id);


CREATE INDEX idx_transfer_destination_wallet
    ON transfer (destination_wallet_id);