package com.orepton.demo.mapper;

import com.orepton.demo.dto.UserRequest;
import com.orepton.demo.dto.UserResponse;
import com.orepton.demo.entity.User;

public class UserMapper {

    public User toEntity(UserRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setAge(request.getAge());
        return user;
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getAge()
        );
    }
}
