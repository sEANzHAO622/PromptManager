CREATE TABLE prompt (
    id UUID NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    tags TEXT,
    owner_id UUID NOT NULL,
    organization_id UUID,
    visibility VARCHAR(50) NOT NULL DEFAULT 'PRIVATE',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    PRIMARY KEY (id),
    CONSTRAINT fk_prompt_owner FOREIGN KEY (owner_id) REFERENCES users (id)
);

CREATE INDEX idx_prompt_owner ON prompt(owner_id);
CREATE INDEX idx_prompt_org ON prompt(organization_id);
CREATE INDEX idx_prompt_visibility ON prompt(visibility);
