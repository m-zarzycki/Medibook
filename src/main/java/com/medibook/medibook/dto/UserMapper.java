package com.medibook.medibook.dto;

import com.medibook.medibook.entity.User;

public class UserMapper
{
    public static UserResponse toResponse(User user)
    {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhone(),
                user.getRole().name()
        );
    }
}