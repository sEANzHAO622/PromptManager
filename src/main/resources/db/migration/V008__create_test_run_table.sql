CREATE TABLE test_run (
    id UUID NOT NULL,
    test_suite_id UUID NOT NULL,
    status VARCHAR(50) NOT NULL,
    started_at TIMESTAMP WITH TIME ZONE,
    completed_at TIMESTAMP WITH TIME ZONE,
    summary TEXT,
    organization_id UUID,
    visibility VARCHAR(50) NOT NULL DEFAULT 'PRIVATE',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    PRIMARY KEY (id),
    CONSTRAINT fk_test_run_suite FOREIGN KEY (test_suite_id) REFERENCES test_suite (id) ON DELETE CASCADE
);

CREATE INDEX idx_test_run_suite ON test_run(test_suite_id);
CREATE INDEX idx_test_run_status ON test_run(status);
