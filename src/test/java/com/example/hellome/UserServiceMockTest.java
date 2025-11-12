package com.example.hellome;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.ArgumentCaptor;

@ExtendWith(MockitoExtension.class)
public class UserServiceMockTest {

    @Mock
    UserRepository repository;

    @InjectMocks
    UserService service;

    @Test
    public void getWelcomeMessage_withMockedRepository_returnsGreeting() {
        when(repository.findById("1")).thenReturn(new User("1", "Alice"));

        String msg = service.getWelcomeMessage("1");
        assertEquals("Welcome, Alice", msg);
    }

    @Test
    public void registerUser_callsRepositorySave() {
        service.registerUser("2", "Bob");
        // verify that repository.save was called and capture the argument
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        verify(repository).save(captor.capture());
        User saved = captor.getValue();
        assertEquals("2", saved.getId());
        assertEquals("Bob", saved.getName());
    }
}
