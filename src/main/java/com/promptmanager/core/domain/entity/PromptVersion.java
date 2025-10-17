package com.promptmanager.core.domain.entity;

import com.promptmanager.core.domain.converter.ListJsonConverter;
import com.promptmanager.core.domain.converter.MapJsonConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "prompt_version")
public class PromptVersion extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "prompt_id", nullable = false)
    private Prompt prompt;

    @NotNull
    @Column(name = "version_number", nullable = false)
    private Integer versionNumber;

    @NotBlank
    @Column(name = "content", columnDefinition = "TEXT", nullable = false)
    private String content;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Convert(converter = MapJsonConverter.class)
    @Column(name = "variable_schema", columnDefinition = "TEXT")
    private Map<String, Object> variableSchema = new HashMap<>();

    @Convert(converter = ListJsonConverter.class)
    @Column(name = "model_variants", columnDefinition = "TEXT")
    private List<String> modelVariants = new ArrayList<>();

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = false;

    public Prompt getPrompt() {
        return prompt;
    }

    public void setPrompt(Prompt prompt) {
        this.prompt = prompt;
    }

    public Integer getVersionNumber() {
        return versionNumber;
    }

    public void setVersionNumber(Integer versionNumber) {
        this.versionNumber = versionNumber;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Map<String, Object> getVariableSchema() {
        return new HashMap<>(variableSchema);
    }

    public void setVariableSchema(Map<String, Object> variableSchema) {
        this.variableSchema.clear();
        if (variableSchema != null) {
            this.variableSchema.putAll(variableSchema);
        }
    }

    public List<String> getModelVariants() {
        return new ArrayList<>(modelVariants);
    }

    public void setModelVariants(List<String> modelVariants) {
        this.modelVariants.clear();
        if (modelVariants != null) {
            this.modelVariants.addAll(modelVariants);
        }
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}
