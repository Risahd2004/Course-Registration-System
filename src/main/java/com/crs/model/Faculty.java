package com.crs.model;

import com.crs.enums.UserRole;
import jakarta.persistence.*;

/**
 * Represents a faculty member.
 * Demonstrates: Inheritance (extends User)
 */
@Entity
@Table(name = "faculty")
public class Faculty extends User {

    @Column(unique = true, nullable = false)
    private String facultyId;

    @Column(nullable = false)
    private String department;

    private String specialization;

    private String officeLocation;

    // ---- Constructors ----
    public Faculty() { super(); setRole(UserRole.FACULTY); }

    public Faculty(String username, String password, String fullName,
                   String email, String facultyId, String department) {
        super(username, password, fullName, email, UserRole.FACULTY);
        this.facultyId  = facultyId;
        this.department = department;
    }

    @Override
    public String getDashboardTitle() {
        return "Faculty Dashboard – " + getFullName() + " (" + department + ")";
    }

    // ---- Getters & Setters ----
    public String getFacultyId()              { return facultyId; }
    public void   setFacultyId(String id)     { this.facultyId = id; }
    public String getDepartment()             { return department; }
    public void   setDepartment(String d)     { this.department = d; }
    public String getSpecialization()         { return specialization; }
    public void   setSpecialization(String s) { this.specialization = s; }
    public String getOfficeLocation()         { return officeLocation; }
    public void   setOfficeLocation(String o) { this.officeLocation = o; }
}
