package com.example.documentvault.models;

import com.example.documentvault.enums.Authorization;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Entity @AllArgsConstructor @NoArgsConstructor
@Setter @Getter
public class Admin extends Person {
    private List<Authorization> authorizations = new ArrayList<>();
    private boolean isActive;
}
