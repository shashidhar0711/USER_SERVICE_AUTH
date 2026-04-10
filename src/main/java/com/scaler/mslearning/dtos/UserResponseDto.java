package com.scaler.mslearning.dtos;

import com.scaler.mslearning.models.Roles;
import com.scaler.mslearning.models.User;
import lombok.Data;

import java.util.List;

@Data
public class UserResponseDto {
    private String name;
    private String email;
    private List<Roles> roles;

    public static UserResponseDto from(User user) {
        UserResponseDto userResponse = new UserResponseDto();
        userResponse.setEmail(user.getEmail());
        userResponse.setName(user.getName());
        userResponse.setRoles(user.getRoles());

        return userResponse;
    }
}
