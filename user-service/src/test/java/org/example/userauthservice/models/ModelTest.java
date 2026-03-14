package org.example.userauthservice.models;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    // ==================== USER MODEL TESTS ====================

    @Test
    void user_SetAndGetEmail_ShouldWorkCorrectly() {
        // Arrange
        User user = new User();
        String email = "test@example.com";

        // Act
        user.setEmail(email);

        // Assert
        assertEquals(email, user.getEmail());
    }

    @Test
    void user_SetAndGetPassword_ShouldWorkCorrectly() {
        // Arrange
        User user = new User();
        String password = "securePassword123";

        // Act
        user.setPassword(password);

        // Assert
        assertEquals(password, user.getPassword());
    }

    @Test
    void user_SetAndGetName_ShouldWorkCorrectly() {
        // Arrange
        User user = new User();
        String name = "John Doe";

        // Act
        user.setName(name);

        // Assert
        assertEquals(name, user.getName());
    }

    @Test
    void user_SetAndGetRoles_ShouldWorkCorrectly() {
        // Arrange
        User user = new User();
        Role role1 = new Role();
        role1.setValue("ADMIN");
        Role role2 = new Role();
        role2.setValue("USER");
        List<Role> roles = new ArrayList<>();
        roles.add(role1);
        roles.add(role2);

        // Act
        user.setRoles(roles);

        // Assert
        assertEquals(2, user.getRoles().size());
        assertEquals("ADMIN", user.getRoles().get(0).getValue());
        assertEquals("USER", user.getRoles().get(1).getValue());
    }

    @Test
    void user_DefaultRoles_ShouldBeEmptyList() {
        // Arrange & Act
        User user = new User();

        // Assert
        assertNotNull(user.getRoles());
        assertTrue(user.getRoles().isEmpty());
    }

    @Test
    void user_InheritedBaseModelFields_ShouldWorkCorrectly() {
        // Arrange
        User user = new User();
        Date now = new Date();

        // Act
        user.setId(1L);
        user.setCreatedAt(now);
        user.setLastUpdatedAt(now);
        user.setState(State.ACTIVE);

        // Assert
        assertEquals(1L, user.getId());
        assertEquals(now, user.getCreatedAt());
        assertEquals(now, user.getLastUpdatedAt());
        assertEquals(State.ACTIVE, user.getState());
    }

    // ==================== ROLE MODEL TESTS ====================

    @Test
    void role_SetAndGetValue_ShouldWorkCorrectly() {
        // Arrange
        Role role = new Role();
        String value = "ADMIN";

        // Act
        role.setValue(value);

        // Assert
        assertEquals(value, role.getValue());
    }

    @Test
    void role_InheritedBaseModelFields_ShouldWorkCorrectly() {
        // Arrange
        Role role = new Role();
        Date now = new Date();

        // Act
        role.setId(1L);
        role.setCreatedAt(now);
        role.setLastUpdatedAt(now);
        role.setState(State.INACTIVE);

        // Assert
        assertEquals(1L, role.getId());
        assertEquals(now, role.getCreatedAt());
        assertEquals(now, role.getLastUpdatedAt());
        assertEquals(State.INACTIVE, role.getState());
    }

    @Test
    void role_WithNullValue_ShouldAcceptNull() {
        // Arrange
        Role role = new Role();

        // Act
        role.setValue(null);

        // Assert
        assertNull(role.getValue());
    }

    // ==================== SESSION MODEL TESTS ====================

    @Test
    void session_SetAndGetToken_ShouldWorkCorrectly() {
        // Arrange
        Session session = new Session();
        String token = "jwt.token.string";

        // Act
        session.setToken(token);

        // Assert
        assertEquals(token, session.getToken());
    }

    @Test
    void session_SetAndGetUser_ShouldWorkCorrectly() {
        // Arrange
        Session session = new Session();
        User user = new User();
        user.setId(1L);
        user.setName("Test User");

        // Act
        session.setUser(user);

        // Assert
        assertNotNull(session.getUser());
        assertEquals(1L, session.getUser().getId());
        assertEquals("Test User", session.getUser().getName());
    }

    @Test
    void session_InheritedBaseModelFields_ShouldWorkCorrectly() {
        // Arrange
        Session session = new Session();
        Date now = new Date();

        // Act
        session.setId(1L);
        session.setCreatedAt(now);
        session.setLastUpdatedAt(now);
        session.setState(State.ACTIVE);

        // Assert
        assertEquals(1L, session.getId());
        assertEquals(now, session.getCreatedAt());
        assertEquals(now, session.getLastUpdatedAt());
        assertEquals(State.ACTIVE, session.getState());
    }

    @Test
    void session_WithNullUser_ShouldAcceptNull() {
        // Arrange
        Session session = new Session();

        // Act
        session.setUser(null);

        // Assert
        assertNull(session.getUser());
    }

    @Test
    void session_WithNullToken_ShouldAcceptNull() {
        // Arrange
        Session session = new Session();

        // Act
        session.setToken(null);

        // Assert
        assertNull(session.getToken());
    }

    // ==================== BASE MODEL TESTS ====================

    @Test
    void baseModel_SetAndGetId_ShouldWorkCorrectly() {
        // Arrange - Use User as concrete implementation of BaseModel
        User baseModel = new User();

        // Act
        baseModel.setId(100L);

        // Assert
        assertEquals(100L, baseModel.getId());
    }

    @Test
    void baseModel_SetAndGetCreatedAt_ShouldWorkCorrectly() {
        // Arrange
        User baseModel = new User();
        Date createdAt = new Date();

        // Act
        baseModel.setCreatedAt(createdAt);

        // Assert
        assertEquals(createdAt, baseModel.getCreatedAt());
    }

    @Test
    void baseModel_SetAndGetLastUpdatedAt_ShouldWorkCorrectly() {
        // Arrange
        User baseModel = new User();
        Date lastUpdatedAt = new Date();

        // Act
        baseModel.setLastUpdatedAt(lastUpdatedAt);

        // Assert
        assertEquals(lastUpdatedAt, baseModel.getLastUpdatedAt());
    }

    @Test
    void baseModel_SetAndGetState_ShouldWorkCorrectly() {
        // Arrange
        User baseModel = new User();

        // Act & Assert
        baseModel.setState(State.ACTIVE);
        assertEquals(State.ACTIVE, baseModel.getState());

        baseModel.setState(State.INACTIVE);
        assertEquals(State.INACTIVE, baseModel.getState());
    }

    @Test
    void baseModel_WithNullId_ShouldAcceptNull() {
        // Arrange
        User baseModel = new User();

        // Act
        baseModel.setId(null);

        // Assert
        assertNull(baseModel.getId());
    }

    @Test
    void baseModel_WithNullDates_ShouldAcceptNull() {
        // Arrange
        User baseModel = new User();

        // Act
        baseModel.setCreatedAt(null);
        baseModel.setLastUpdatedAt(null);

        // Assert
        assertNull(baseModel.getCreatedAt());
        assertNull(baseModel.getLastUpdatedAt());
    }

    @Test
    void baseModel_WithNullState_ShouldAcceptNull() {
        // Arrange
        User baseModel = new User();

        // Act
        baseModel.setState(null);

        // Assert
        assertNull(baseModel.getState());
    }

    // ==================== STATE ENUM TESTS ====================

    @Test
    void state_ShouldHaveActiveValue() {
        // Assert
        assertEquals("ACTIVE", State.ACTIVE.name());
    }

    @Test
    void state_ShouldHaveInactiveValue() {
        // Assert
        assertEquals("INACTIVE", State.INACTIVE.name());
    }

    @Test
    void state_ValuesShouldContainBothStates() {
        // Arrange
        State[] states = State.values();

        // Assert
        assertEquals(2, states.length);
        assertTrue(containsState(states, State.ACTIVE));
        assertTrue(containsState(states, State.INACTIVE));
    }

    @Test
    void state_ValueOfActive_ShouldReturnActive() {
        // Assert
        assertEquals(State.ACTIVE, State.valueOf("ACTIVE"));
    }

    @Test
    void state_ValueOfInactive_ShouldReturnInactive() {
        // Assert
        assertEquals(State.INACTIVE, State.valueOf("INACTIVE"));
    }

    @Test
    void state_ValueOfInvalid_ShouldThrowException() {
        // Assert
        assertThrows(IllegalArgumentException.class, () -> State.valueOf("INVALID"));
    }

    private boolean containsState(State[] states, State target) {
        for (State state : states) {
            if (state == target) {
                return true;
            }
        }
        return false;
    }
}
