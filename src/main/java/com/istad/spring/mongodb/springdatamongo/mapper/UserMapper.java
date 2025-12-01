package com.istad.spring.mongodb.springdatamongo.mapper;

import com.istad.spring.mongodb.springdatamongo.domain.User;
import com.istad.spring.mongodb.springdatamongo.dto.UserResponse;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // Convert domain model to DTO
    public UserResponse toUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getGender(),
                user.getEmail()
        );
    }

    // Optional: Convert DTO back to domain model (if necessary)
    public User toUser(UserResponse userResponse) {
        return new User(
                userResponse.getName(),
                userResponse.getGender(),
                userResponse.getEmail()
        );
    }
}
