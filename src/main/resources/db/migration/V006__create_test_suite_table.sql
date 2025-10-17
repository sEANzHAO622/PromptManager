CREATE TABLE test_suite (
    id UUID NOT NULL,
    prompt_version_id UUID NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    config TEXT,
    organization_id UUID,
    visibility VARCHAR(50) NOT NULL DEFAULT 'PRIVATE',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    PRIMARY KEY (id),
    CONSTRAINT fk_test_suite_prompt_version FOREIGN KEY (prompt_version_id) REFERENCES prompt_version (id) ON DELETE CASCADE
);

CREATE INDEX idx_test_suite_prompt_version ON test_suite(prompt_version_id);
