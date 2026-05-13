package com.project.demo.demo;

import com.project.demo.entity.Role;
import com.project.demo.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private UUID id;
    private String nom;
    private String email;
    private Role role;
    private String roleDisplayName;
    private boolean enabled;

 /*   public static UserResponse from(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .nom(user.getNom())
                .email(user.getEmail())
                .role(user.getRole())
                .roleDisplayName(user.getRole().getDisplayName())
                .enabled(user.isEnabled())
                .build();
    }*/
}
