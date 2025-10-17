CREATE TABLE share_link (
    id UUID NOT NULL,
    prompt_id UUID NOT NULL,
    token VARCHAR(100) NOT NULL,
    expires_at TIMESTAMP WITH TIME ZONE,
    max_uses INTEGER,
    current_uses INTEGER NOT NULL DEFAULT 0,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    organization_id UUID,
    visibility VARCHAR(50) NOT NULL DEFAULT 'PRIVATE',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    PRIMARY KEY (id),
    CONSTRAINT fk_share_link_prompt FOREIGN KEY (prompt_id) REFERENCES prompt (id) ON DELETE CASCADE,
    CONSTRAINT uk_share_link_token UNIQUE (token)
);

CREATE INDEX idx_share_link_prompt ON share_link(prompt_id);
CREATE INDEX idx_share_link_token ON share_link(token);
CREATE INDEX idx_share_link_active ON share_link(is_active);
