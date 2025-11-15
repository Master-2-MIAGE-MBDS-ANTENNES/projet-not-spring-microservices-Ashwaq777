package com.exam.userservice.mapper;

import com.exam.userservice.dto.UserDTO;
import com.exam.userservice.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO toDTO(User user) {
        if (user == null) return null;
        return new UserDTO(
                user.getId(),
                user.getNom(),
                user.getPrenom(),
                user.getEmail()
        );
    }

    public User toEntity(UserDTO dto) {
        if (dto == null) return null;
        return new User(
                dto.getId(),
                dto.getNom(),
                dto.getPrenom(),
                dto.getEmail()
        );
    }
}