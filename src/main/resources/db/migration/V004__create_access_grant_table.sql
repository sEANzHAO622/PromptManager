CREATE TABLE access_grant (
    id UUID NOT NULL,
    prompt_id UUID NOT NULL,
    user_id UUID NOT NULL,
    access_level VARCHAR(50) NOT NULL,
    organization_id UUID,
    visibility VARCHAR(50) NOT NULL DEFAULT 'PRIVATE',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    PRIMARY KEY (id),
    CONSTRAINT fk_access_grant_prompt FOREIGN KEY (prompt_id) REFERENCES prompt (id) ON DELETE CASCADE,
    CONSTRAINT fk_access_grant_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT uk_access_grant UNIQUE (prompt_id, user_id)
);

CREATE INDEX idx_access_grant_prompt ON access_grant(prompt_id);
CREATE INDEX idx_access_grant_user ON access_grant(user_id);
