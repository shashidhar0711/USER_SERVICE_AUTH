package com.scaler.mslearning.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import java.util.Date;

@Data
@Entity
public class Token extends BaseModel {
    private Date expiry;
    private boolean valid;
    private String value;

    @ManyToOne
    private User user;
}
