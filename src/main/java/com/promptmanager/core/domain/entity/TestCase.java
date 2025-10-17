package com.promptmanager.core.domain.entity;

import com.promptmanager.core.domain.converter.MapJsonConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "test_case")
public class TestCase extends BaseEntity {

    @NotBlank
    @Size(max = 255)
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Convert(converter = MapJsonConverter.class)
    @Column(name = "input_variables", columnDefinition = "TEXT", nullable = false)
    private Map<String, Object> inputVariables = new HashMap<>();

    @Column(name = "expected_output", columnDefinition = "TEXT")
    private String expectedOutput;

    @Convert(converter = MapJsonConverter.class)
    @Column(name = "assertions", columnDefinition = "TEXT")
    private Map<String, Object> assertions = new HashMap<>();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "test_suite_id", nullable = false)
    private TestSuite testSuite;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Map<String, Object> getInputVariables() {
        return new HashMap<>(inputVariables);
    }

    public void setInputVariables(Map<String, Object> inputVariables) {
        this.inputVariables.clear();
        if (inputVariables != null) {
            this.inputVariables.putAll(inputVariables);
        }
    }

    public String getExpectedOutput() {
        return expectedOutput;
    }

    public void setExpectedOutput(String expectedOutput) {
        this.expectedOutput = expectedOutput;
    }

    public Map<String, Object> getAssertions() {
        return new HashMap<>(assertions);
    }

    public void setAssertions(Map<String, Object> assertions) {
        this.assertions.clear();
        if (assertions != null) {
            this.assertions.putAll(assertions);
        }
    }

    public TestSuite getTestSuite() {
        return testSuite;
    }

    public void setTestSuite(TestSuite testSuite) {
        this.testSuite = testSuite;
    }
}
