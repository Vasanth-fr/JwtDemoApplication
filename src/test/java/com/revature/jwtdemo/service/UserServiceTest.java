package com.revature.jwtdemo.service;

import com.revature.jwtdemo.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    void shouldRegisterUserAndEncodePassword() {
        User user = new User("testuser", "testpass");
        userService.register(user);

        User savedUser = userService.findByUsername("testuser");

        assertNotNull(savedUser);
        assertEquals("testuser", savedUser.getUsername());
        assertNotEquals("testpass", savedUser.getPassword());
    }
}
