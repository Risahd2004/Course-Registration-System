package com.crs.model;

import com.crs.enums.UserRole;
import jakarta.persistence.*;

/**
 * Represents an administrative staff member.
 * Demonstrates: Inheritance (extends User)
 */
@Entity
@Table(name = "admins")
public class Admin extends User {

    @Column(unique = true, nullable = false)
    private String adminId;

    private String department;

    // ---- Constructors ----
    public Admin() { super(); setRole(UserRole.ADMIN); }

    public Admin(String username, String password, String fullName,
                 String email, String adminId) {
        super(username, password, fullName, email, UserRole.ADMIN);
        this.adminId = adminId;
    }

    @Override
    public String getDashboardTitle() {
        return "Admin Dashboard – " + getFullName();
    }

    // ---- Getters & Setters ----
    public String getAdminId()            { return adminId; }
    public void   setAdminId(String id)   { this.adminId = id; }
    public String getDepartment()         { return department; }
    public void   setDepartment(String d) { this.department = d; }
}
