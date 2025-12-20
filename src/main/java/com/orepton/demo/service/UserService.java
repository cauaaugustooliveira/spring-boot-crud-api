package com.orepton.demo.service;

import com.orepton.demo.dto.UserRequest;
import com.orepton.demo.dto.UserResponse;
import com.orepton.demo.entity.User;
import com.orepton.demo.exception.ResourceNotFoundException;
import com.orepton.demo.mapper.UserMapper;
import com.orepton.demo.repository.UserRepository;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    private final UserMapper mapper;
    private final UserRepository repository;

    public UserService(UserMapper mapper, UserRepository repository) {
        this.mapper = mapper;
        this.repository = repository;
    }

    public UserResponse create(UserRequest request) {
        User user = mapper.toEntity(request);
        User saved = repository.save(user);
        return mapper.toResponse(saved);
    }

    public List<UserResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public UserResponse findById(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found!"));
        return mapper.toResponse(user);
    }

    public UserResponse update(Long id, UserRequest request) {
        User user = repository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("User not found!"));

        user.setName(request.getName());
        user.setAge(request.getAge());
        return mapper.toResponse(user);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw  new ResourceNotFoundException("User not found!");
        }
        repository.deleteById(id);
    }
}
