package com.promptmanager.core;

import static org.assertj.core.api.Assertions.assertThat;

import com.promptmanager.core.domain.entity.AccessGrant;
import com.promptmanager.core.domain.entity.AuditLog;
import com.promptmanager.core.domain.entity.PlazaItem;
import com.promptmanager.core.domain.entity.Prompt;
import com.promptmanager.core.domain.entity.PromptVersion;
import com.promptmanager.core.domain.entity.ShareLink;
import com.promptmanager.core.domain.entity.TestCase;
import com.promptmanager.core.domain.entity.TestRun;
import com.promptmanager.core.domain.entity.TestSuite;
import com.promptmanager.core.domain.entity.User;
import com.promptmanager.core.domain.enums.AccessLevel;
import com.promptmanager.core.domain.enums.AuditAction;
import com.promptmanager.core.domain.enums.PlazaItemStatus;
import com.promptmanager.core.domain.enums.TestRunStatus;
import com.promptmanager.core.domain.enums.VisibilityType;
import com.promptmanager.core.repository.AccessGrantRepository;
import com.promptmanager.core.repository.AuditLogRepository;
import com.promptmanager.core.repository.PlazaItemRepository;
import com.promptmanager.core.repository.PromptRepository;
import com.promptmanager.core.repository.PromptVersionRepository;
import com.promptmanager.core.repository.ShareLinkRepository;
import com.promptmanager.core.repository.TestCaseRepository;
import com.promptmanager.core.repository.TestRunRepository;
import com.promptmanager.core.repository.TestSuiteRepository;
import com.promptmanager.core.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class RepositoryIntegrationTest {

    @Autowired
    private Flyway flyway;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PromptRepository promptRepository;

    @Autowired
    private PromptVersionRepository promptVersionRepository;

    @Autowired
    private AccessGrantRepository accessGrantRepository;

    @Autowired
    private ShareLinkRepository shareLinkRepository;

    @Autowired
    private TestSuiteRepository testSuiteRepository;

    @Autowired
    private TestCaseRepository testCaseRepository;

    @Autowired
    private TestRunRepository testRunRepository;

    @Autowired
    private PlazaItemRepository plazaItemRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @PersistenceContext
    private EntityManager entityManager;

    private User owner;
    private User collaborator;

    @BeforeEach
    void setUp() {
        owner = createUser("owner", "owner@example.com");
        collaborator = createUser("collaborator", "collaborator@example.com");
    }

    @Test
    void flywayMigrationsShouldApply() {
        var applied = flyway.info().applied();
        assertThat(applied).isNotEmpty();
        assertThat(applied.length).isGreaterThanOrEqualTo(10);
    }

    @Test
    void shouldPersistAndLoadDomainGraph() {
        Prompt prompt = new Prompt();
        prompt.setName("Knowledge Base Support");
        prompt.setDescription("Prompt used for customer support questions");
        prompt.setOwner(owner);
        prompt.setVisibility(VisibilityType.ORGANIZATION);
        prompt.setTags(List.of("support", "customer"));
        prompt = promptRepository.save(prompt);

        PromptVersion version = new PromptVersion();
        version.setPrompt(prompt);
        version.setVersionNumber(1);
        version.setContent("Answer the user's question based on the knowledge base");
        version.setDescription("Initial version");
        version.setVariableSchema(Map.of(
                "type", "object",
                "properties", Map.of(
                        "question", Map.of("type", "string")
                )));
        version.setModelVariants(List.of("gpt-4", "gpt-4-turbo"));
        version.setIsActive(true);
        version = promptVersionRepository.save(version);

        AccessGrant grant = new AccessGrant();
        grant.setPrompt(prompt);
        grant.setUser(collaborator);
        grant.setAccessLevel(AccessLevel.EDIT);
        accessGrantRepository.save(grant);

        ShareLink shareLink = new ShareLink();
        shareLink.setPrompt(prompt);
        shareLink.setToken(UUID.randomUUID().toString());
        shareLink.setExpiresAt(OffsetDateTime.now().plusDays(2));
        shareLink.setMaxUses(10);
        shareLinkRepository.save(shareLink);

        TestSuite testSuite = new TestSuite();
        testSuite.setPromptVersion(version);
        testSuite.setName("Primary Scenarios");
        testSuite.setDescription("Ensures core flows work");
        testSuite.setConfig(Map.of("retry", 1));
        testSuite = testSuiteRepository.save(testSuite);

        TestCase testCase = new TestCase();
        testCase.setTestSuite(testSuite);
        testCase.setName("Basic Question");
        testCase.setDescription("Customer asks a simple question");
        testCase.setInputVariables(Map.of("question", "How do I reset my password?"));
        testCase.setExpectedOutput("Provide password reset steps");
        testCaseRepository.save(testCase);

        TestRun testRun = new TestRun();
        testRun.setTestSuite(testSuite);
        testRun.setStatus(TestRunStatus.COMPLETED);
        testRun.setStartedAt(OffsetDateTime.now().minusMinutes(5));
        testRun.setCompletedAt(OffsetDateTime.now());
        testRun.setSummary("All scenarios passed");
        testRunRepository.save(testRun);

        PlazaItem plazaItem = new PlazaItem();
        plazaItem.setPromptVersion(version);
        plazaItem.setAuthor(owner);
        plazaItem.setTitle("Support Agent Helper");
        plazaItem.setDescription("Helps agents answer customer questions quickly");
        plazaItem.setStatus(PlazaItemStatus.PUBLISHED);
        plazaItem.setCategories(List.of("support", "automation"));
        plazaItem.setMetadata(Map.of("industry", "saas"));
        plazaItem.setDownloads(25);
        plazaItemRepository.save(plazaItem);

        AuditLog auditLog = new AuditLog();
        auditLog.setEntityType("PROMPT");
        auditLog.setEntityId(prompt.getId());
        auditLog.setAction(AuditAction.CREATE);
        auditLog.setOccurredAt(OffsetDateTime.now());
        auditLog.setActor(owner);
        auditLog.setDetails(Map.of("description", "Prompt created"));
        auditLogRepository.save(auditLog);

        entityManager.flush();
        entityManager.clear();

        Prompt persistedPrompt = promptRepository.findById(prompt.getId()).orElseThrow();
        assertThat(persistedPrompt.getVersions()).hasSize(1);
        assertThat(persistedPrompt.getAccessGrants()).hasSize(1);
        assertThat(persistedPrompt.getShareLinks()).hasSize(1);
        assertThat(persistedPrompt.getVisibility()).isEqualTo(VisibilityType.ORGANIZATION);

        PromptVersion persistedVersion = promptVersionRepository
                .findByPromptIdAndVersionNumber(prompt.getId(), 1)
                .orElseThrow();
        assertThat(persistedVersion.getVariableSchema())
                .containsEntry("type", "object");
        assertThat(persistedVersion.getModelVariants())
                .containsExactlyInAnyOrder("gpt-4", "gpt-4-turbo");

        TestSuite persistedSuite = testSuiteRepository.findById(testSuite.getId()).orElseThrow();
        assertThat(persistedSuite.getConfig()).containsEntry("retry", 1);

        List<TestCase> cases = testCaseRepository.findByTestSuiteId(testSuite.getId());
        assertThat(cases).hasSize(1);
        assertThat(cases.get(0).getInputVariables()).containsKey("question");

        List<TestRun> runs = testRunRepository.findByTestSuiteId(testSuite.getId());
        assertThat(runs).hasSize(1);
        assertThat(runs.get(0).getStatus()).isEqualTo(TestRunStatus.COMPLETED);

        ShareLink persistedLink = shareLinkRepository.findByToken(shareLink.getToken()).orElseThrow();
        assertThat(persistedLink.getPrompt().getId()).isEqualTo(prompt.getId());
        assertThat(persistedLink.getCurrentUses()).isZero();

        PlazaItem persistedItem = plazaItemRepository.findById(plazaItem.getId()).orElseThrow();
        assertThat(persistedItem.getCategories()).contains("support");
        assertThat(persistedItem.getDownloads()).isEqualTo(25);

        List<AuditLog> auditLogs = auditLogRepository.findByEntityId(prompt.getId());
        assertThat(auditLogs).hasSize(1);
        assertThat(auditLogs.get(0).getDetails()).containsEntry("description", "Prompt created");
        assertThat(auditLogs.get(0).getActor()).isNotNull();
        assertThat(auditLogs.get(0).getCreatedAt()).isNotNull();
    }

    private User createUser(String username, String email) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setFullName(username);
        user.setVisibility(VisibilityType.PRIVATE);
        return userRepository.save(user);
    }
}
