package com.crs.model;

import com.crs.enums.UserRole;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a student user.
 * Demonstrates: Inheritance (extends User), Encapsulation
 */
@Entity
@Table(name = "students")
public class Student extends User {

    @Column(unique = true, nullable = false)
    private String studentId;

    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private String program;

    private int yearOfStudy;

    private String contactNumber;

    private String address;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Enrollment> enrollments = new ArrayList<>();

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<AcademicRecord> academicRecords = new ArrayList<>();

    // ---- Constructors ----
    public Student() { super(); setRole(UserRole.STUDENT); }

    public Student(String username, String password, String fullName,
                   String email, String studentId, String program) {
        super(username, password, fullName, email, UserRole.STUDENT);
        this.studentId = studentId;
        this.program   = program;
    }

    @Override
    public String getDashboardTitle() {
        return "Student Dashboard – " + getFullName();
    }

    // ---- Getters & Setters ----
    public String getStudentId()              { return studentId; }
    public void   setStudentId(String id)     { this.studentId = id; }
    public LocalDate getDateOfBirth()         { return dateOfBirth; }
    public void   setDateOfBirth(LocalDate d) { this.dateOfBirth = d; }
    public String getProgram()                { return program; }
    public void   setProgram(String p)        { this.program = p; }
    public int    getYearOfStudy()            { return yearOfStudy; }
    public void   setYearOfStudy(int y)       { this.yearOfStudy = y; }
    public String getContactNumber()          { return contactNumber; }
    public void   setContactNumber(String c)  { this.contactNumber = c; }
    public String getAddress()                { return address; }
    public void   setAddress(String a)        { this.address = a; }
    public List<Enrollment> getEnrollments()  { return enrollments; }
    public List<AcademicRecord> getAcademicRecords() { return academicRecords; }
}
