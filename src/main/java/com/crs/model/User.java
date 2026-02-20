package com.crs.model;

import com.crs.enums.UserRole;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Abstract base class for all system users.
 * Demonstrates: Abstraction, Encapsulation, Inheritance (base)
 */
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // ---- Constructors ----
    protected User() {}

    protected User(String username, String password, String fullName,
                   String email, UserRole role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email    = email;
        this.role     = role;
    }

    // ---- Lifecycle ----
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // ---- Abstract behaviour ----
    public abstract String getDashboardTitle();

    // ---- Getters & Setters ----
    public Long getId()                   { return id; }
    public String getUsername()           { return username; }
    public void   setUsername(String u)   { this.username = u; }
    public String getPassword()           { return password; }
    public void   setPassword(String p)   { this.password = p; }
    public String getFullName()           { return fullName; }
    public void   setFullName(String n)   { this.fullName = n; }
    public String getEmail()              { return email; }
    public void   setEmail(String e)      { this.email = e; }
    public UserRole getRole()             { return role; }
    protected void setRole(UserRole r)    { this.role = r; }
    public LocalDateTime getCreatedAt()   { return createdAt; }
    public LocalDateTime getUpdatedAt()   { return updatedAt; }

    @Override
    public String toString() {
        return fullName + " [" + role + "]";
    }
}
