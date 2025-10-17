CREATE TABLE plaza_item (
    id UUID NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    prompt_version_id UUID NOT NULL,
    author_id UUID NOT NULL,
    status VARCHAR(50) NOT NULL,
    categories TEXT,
    metadata TEXT,
    downloads INTEGER NOT NULL DEFAULT 0,
    rating DOUBLE PRECISION,
    organization_id UUID,
    visibility VARCHAR(50) NOT NULL DEFAULT 'PRIVATE',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    PRIMARY KEY (id),
    CONSTRAINT fk_plaza_item_prompt_version FOREIGN KEY (prompt_version_id) REFERENCES prompt_version (id) ON DELETE CASCADE,
    CONSTRAINT fk_plaza_item_author FOREIGN KEY (author_id) REFERENCES users (id)
);

CREATE INDEX idx_plaza_item_status ON plaza_item(status);
CREATE INDEX idx_plaza_item_author ON plaza_item(author_id);
CREATE INDEX idx_plaza_item_version ON plaza_item(prompt_version_id);
