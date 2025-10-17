CREATE TABLE test_case (
    id UUID NOT NULL,
    test_suite_id UUID NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    input_variables TEXT NOT NULL,
    expected_output TEXT,
    assertions TEXT,
    organization_id UUID,
    visibility VARCHAR(50) NOT NULL DEFAULT 'PRIVATE',
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    PRIMARY KEY (id),
    CONSTRAINT fk_test_case_suite FOREIGN KEY (test_suite_id) REFERENCES test_suite (id) ON DELETE CASCADE
);

CREATE INDEX idx_test_case_suite ON test_case(test_suite_id);
