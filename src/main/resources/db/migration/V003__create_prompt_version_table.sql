CREATE TABLE prompt_version (
    id UUID NOT NULL,
    prompt_id UUID NOT NULL,
    version_number INTEGER NOT NULL,
    content TEXT NOT NULL,
    description TEXT,
    variable_schema TEXT,
    model_variants TEXT,
    is_active BOOLEAN NOT NULL DEFAULT FALSE,
    organization_id UUID,
    visibility VARCHAR(50) NOT NULL DEFAULT 'PRIVATE',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    PRIMARY KEY (id),
    CONSTRAINT fk_prompt_version_prompt FOREIGN KEY (prompt_id) REFERENCES prompt (id) ON DELETE CASCADE,
    CONSTRAINT uk_prompt_version UNIQUE (prompt_id, version_number)
);

CREATE INDEX idx_prompt_version_prompt ON prompt_version(prompt_id);
CREATE INDEX idx_prompt_version_active ON prompt_version(is_active);
CREATE INDEX idx_prompt_version_org ON prompt_version(organization_id);
