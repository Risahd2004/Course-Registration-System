package com.crs.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Represents a course offered by the institute.
 * Demonstrates: Encapsulation, Association (self-referencing ManyToMany for prerequisites)
 */
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String courseCode;

    @Column(nullable = false)
    private String title;

    private int creditHours;

    @Column(nullable = false)
    private String department;

    @Column(length = 1000)
    private String description;

    private int maxEnrollment;

    private boolean active = true;

    // Self-referencing prerequisites
    @ManyToMany
    @JoinTable(
        name = "course_prerequisites",
        joinColumns = @JoinColumn(name = "course_id"),
        inverseJoinColumns = @JoinColumn(name = "prerequisite_id")
    )
    private Set<Course> prerequisites = new HashSet<>();

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Enrollment> enrollments = new ArrayList<>();

    // ---- Constructors ----
    public Course() {}

    public Course(String courseCode, String title, int creditHours,
                  String department, int maxEnrollment) {
        this.courseCode    = courseCode;
        this.title         = title;
        this.creditHours   = creditHours;
        this.department    = department;
        this.maxEnrollment = maxEnrollment;
    }

    // ---- Business methods ----
    public int getCurrentEnrollment() {
        return (int) enrollments.stream()
                .filter(e -> e.getStatus() == com.crs.enums.EnrollmentStatus.ENROLLED)
                .count();
    }

    public int getAvailableSeats() {
        return maxEnrollment - getCurrentEnrollment();
    }

    public boolean hasAvailableSeats() {
        return getAvailableSeats() > 0;
    }

    // ---- Getters & Setters ----
    public Long getId()                         { return id; }
    public String getCourseCode()               { return courseCode; }
    public void   setCourseCode(String c)       { this.courseCode = c; }
    public String getTitle()                    { return title; }
    public void   setTitle(String t)            { this.title = t; }
    public int    getCreditHours()              { return creditHours; }
    public void   setCreditHours(int c)         { this.creditHours = c; }
    public String getDepartment()               { return department; }
    public void   setDepartment(String d)       { this.department = d; }
    public String getDescription()              { return description; }
    public void   setDescription(String d)      { this.description = d; }
    public int    getMaxEnrollment()            { return maxEnrollment; }
    public void   setMaxEnrollment(int m)       { this.maxEnrollment = m; }
    public boolean isActive()                   { return active; }
    public void    setActive(boolean a)         { this.active = a; }
    public Set<Course> getPrerequisites()       { return prerequisites; }
    public void setPrerequisites(Set<Course> p) { this.prerequisites = p; }
    public List<Enrollment> getEnrollments()    { return enrollments; }

    @Override
    public String toString() { return courseCode + " – " + title; }
}
