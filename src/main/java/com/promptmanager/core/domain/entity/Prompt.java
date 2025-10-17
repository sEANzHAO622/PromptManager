package com.promptmanager.core.domain.entity;

import com.promptmanager.core.domain.converter.ListJsonConverter;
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
import java.util.List;

@Entity
@Table(name = "prompt")
public class Prompt extends BaseEntity {

    @NotBlank
    @Size(max = 255)
    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Convert(converter = ListJsonConverter.class)
    @Column(name = "tags", columnDefinition = "TEXT")
    private List<String> tags = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @OneToMany(mappedBy = "prompt", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PromptVersion> versions = new ArrayList<>();

    @OneToMany(mappedBy = "prompt", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AccessGrant> accessGrants = new ArrayList<>();

    @OneToMany(mappedBy = "prompt", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ShareLink> shareLinks = new ArrayList<>();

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

    public List<String> getTags() {
        return Collections.unmodifiableList(tags);
    }

    public void setTags(List<String> tags) {
        this.tags.clear();
        if (tags != null) {
            this.tags.addAll(tags);
        }
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public List<PromptVersion> getVersions() {
        return versions;
    }

    public List<AccessGrant> getAccessGrants() {
        return accessGrants;
    }

    public List<ShareLink> getShareLinks() {
        return shareLinks;
    }

    public void addVersion(PromptVersion version) {
        if (!versions.contains(version)) {
            versions.add(version);
            version.setPrompt(this);
        }
    }

    public void addAccessGrant(AccessGrant grant) {
        if (!accessGrants.contains(grant)) {
            accessGrants.add(grant);
            grant.setPrompt(this);
        }
    }

    public void addShareLink(ShareLink shareLink) {
        if (!shareLinks.contains(shareLink)) {
            shareLinks.add(shareLink);
            shareLink.setPrompt(this);
        }
    }

    public void removeVersion(PromptVersion version) {
        if (versions.remove(version)) {
            version.setPrompt(null);
        }
    }

    public void removeAccessGrant(AccessGrant grant) {
        if (accessGrants.remove(grant)) {
            grant.setPrompt(null);
        }
    }

    public void removeShareLink(ShareLink shareLink) {
        if (shareLinks.remove(shareLink)) {
            shareLink.setPrompt(null);
        }
    }
}
