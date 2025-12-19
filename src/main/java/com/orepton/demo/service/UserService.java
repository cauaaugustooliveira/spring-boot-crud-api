package com.orepton.demo.service;

import com.orepton.demo.dto.UserRequest;
import com.orepton.demo.dto.UserResponse;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final List<UserResponse> users = new ArrayList<>();
    private Long nextId = 1L;

    public UserResponse create(UserRequest request) {
        UserResponse user = new UserResponse(
                nextId++,
                request.getName(),
                request.getAge()
        );

        users.add(user);
        return user;
    }

    public List<UserResponse> findAll() {
        return users;
    }

    public UserResponse findById(Long id) {
        return users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public UserResponse update(Long id, UserRequest request) {
        UserResponse user = findById(id);
        if (user == null) return null;

        users.remove(user);
        UserResponse updated = new UserResponse(
                id,
                request.getName(),
                request.getAge()
        );
        users.add(updated);
        return updated;
    }

    public boolean delete(Long id) {
        return users.removeIf(u -> u.getId().equals(id));
    }
}
