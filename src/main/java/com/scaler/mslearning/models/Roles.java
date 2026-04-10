package com.scaler.mslearning.models;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class Roles extends BaseModel {
    private String role;
}
