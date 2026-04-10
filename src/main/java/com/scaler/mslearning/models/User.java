package com.scaler.mslearning.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.NonNull;

import java.util.List;

@Data
@Entity(name = "users")
public class User extends BaseModel {
    private String name;
    private String email;
    private String hashedPassword;
    private boolean is_verified;
    @ManyToMany
    private List<Roles> roles;
}
