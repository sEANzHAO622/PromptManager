package com.promptmanager.core.repository;

import com.promptmanager.core.domain.entity.User;
import com.promptmanager.core.domain.enums.VisibilityType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserRepositoryTest extends BaseRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testCreateUser() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setFullName("Test User");
        user.setVisibility(VisibilityType.PRIVATE);
        user.setActive(true);

        User saved = userRepository.save(user);

        assertNotNull(saved.getId());
        assertEquals("testuser", saved.getUsername());
        assertEquals("test@example.com", saved.getEmail());
        assertNotNull(saved.getCreatedAt());
    }

    @Test
    void testFindByUsername() {
        User user = new User();
        user.setUsername("finduser");
        user.setEmail("finduser@example.com");
        userRepository.save(user);

        Optional<User> found = userRepository.findByUsername("finduser");

        assertTrue(found.isPresent());
        assertEquals("finduser", found.get().getUsername());
    }

    @Test
    void testFindByEmail() {
        User user = new User();
        user.setUsername("emailuser");
        user.setEmail("email@example.com");
        userRepository.save(user);

        Optional<User> found = userRepository.findByEmail("email@example.com");

        assertTrue(found.isPresent());
        assertEquals("email@example.com", found.get().getEmail());
    }

    @Test
    void testExistsByUsername() {
        User user = new User();
        user.setUsername("existuser");
        user.setEmail("exists@example.com");
        userRepository.save(user);

        assertTrue(userRepository.existsByUsername("existuser"));
        assertFalse(userRepository.existsByUsername("nonexistent"));
    }

    @Test
    void testExistsByEmail() {
        User user = new User();
        user.setUsername("emailcheck");
        user.setEmail("check@example.com");
        userRepository.save(user);

        assertTrue(userRepository.existsByEmail("check@example.com"));
        assertFalse(userRepository.existsByEmail("nonexistent@example.com"));
    }
}
