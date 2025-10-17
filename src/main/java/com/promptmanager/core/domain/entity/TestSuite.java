package com.promptmanager.core.domain.entity;

import com.promptmanager.core.domain.converter.MapJsonConverter;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "test_suite")
public class TestSuite extends BaseEntity {

    @NotBlank
    @Size(max = 255)
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Convert(converter = MapJsonConverter.class)
    @Column(name = "config", columnDefinition = "TEXT")
    private Map<String, Object> config = new HashMap<>();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "prompt_version_id", nullable = false)
    private PromptVersion promptVersion;

    @OneToMany(mappedBy = "testSuite", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TestCase> testCases = new ArrayList<>();

    @OneToMany(mappedBy = "testSuite", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TestRun> testRuns = new ArrayList<>();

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

    public Map<String, Object> getConfig() {
        return new HashMap<>(config);
    }

    public void setConfig(Map<String, Object> config) {
        this.config.clear();
        if (config != null) {
            this.config.putAll(config);
        }
    }

    public PromptVersion getPromptVersion() {
        return promptVersion;
    }

    public void setPromptVersion(PromptVersion promptVersion) {
        this.promptVersion = promptVersion;
    }

    public List<TestCase> getTestCases() {
        return Collections.unmodifiableList(testCases);
    }

    public List<TestRun> getTestRuns() {
        return Collections.unmodifiableList(testRuns);
    }

    public void addTestCase(TestCase testCase) {
        if (!testCases.contains(testCase)) {
            testCases.add(testCase);
            testCase.setTestSuite(this);
        }
    }

    public void removeTestCase(TestCase testCase) {
        if (testCases.remove(testCase)) {
            testCase.setTestSuite(null);
        }
    }

    public void addTestRun(TestRun testRun) {
        if (!testRuns.contains(testRun)) {
            testRuns.add(testRun);
            testRun.setTestSuite(this);
        }
    }

    public void removeTestRun(TestRun testRun) {
        if (testRuns.remove(testRun)) {
            testRun.setTestSuite(null);
        }
    }
}
