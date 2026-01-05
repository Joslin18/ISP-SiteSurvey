package com.sitesurvey.usermodule.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")   // important: matches your DB table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String password;

    private boolean active;
}
