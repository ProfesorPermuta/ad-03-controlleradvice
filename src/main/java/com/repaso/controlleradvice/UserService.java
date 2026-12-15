package com.repaso.controlleradvice;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public UserService() {
        create(new User(null, "Ana", "ana@mail.com"));
    }

    public User findById(Long id) {
        User user = users.get(id);
        if (user == null) {
            throw new UserNotFoundException(id);       // el advice lo convierte en 404
        }
        return user;
    }

    public User create(User user) {
        boolean exists = users.values().stream().anyMatch(u -> u.email().equalsIgnoreCase(user.email()));
        if (exists) {
            throw new DuplicateEmailException(user.email());   // 409
        }
        User saved = new User(sequence.incrementAndGet(), user.name(), user.email());
        users.put(saved.id(), saved);
        return saved;
    }
}
