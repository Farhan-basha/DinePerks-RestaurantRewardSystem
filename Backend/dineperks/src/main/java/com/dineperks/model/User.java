package com.dineperks.model;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "users")
@Entity
@Table(
name = "users",
uniqueConstraints = {
@UniqueConstraint(columnNames = "email")
  }
          )
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;


    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;
    private String name;

    @Enumerated(EnumType.STRING)
    private Role role = Role.ROLE_USER;

    // 🔴 FIX: points MUST be int (NOT String)
    private int points;
}
