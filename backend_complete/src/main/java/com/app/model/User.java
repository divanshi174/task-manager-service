package com.app.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")   // IMPORTANT: renamed from "user" to "users"
public class User {

    @Id
    @GeneratedValue
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    private String roles;

    // ---- GETTERS & SETTERS ----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {   // <-- needed by UserDetailsServiceImpl
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {   // <-- needed by UserDetailsServiceImpl
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRoles() {      // <-- needed by UserDetailsServiceImpl
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }
}