package com.crs.model;

import com.crs.enums.EnrollmentStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Represents a student's enrollment in a course for a semester.
 * Demonstrates: Association (ManyToOne relationships)
 */
@Entity
@Table(name = "enrollments",
       uniqueConstraints = @UniqueConstraint(columnNames = {"student_id", "course_id", "semester"}))
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(nullable = false)
    private String semester;   // e.g. "2024/S1"

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnrollmentStatus status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime enrolledAt;

    private LocalDateTime droppedAt;

    // ---- Constructors ----
    public Enrollment() {}

    public Enrollment(Student student, Course course, String semester) {
        this.student    = student;
        this.course     = course;
        this.semester   = semester;
        this.status     = EnrollmentStatus.ENROLLED;
        this.enrolledAt = LocalDateTime.now();
    }

    // ---- Getters & Setters ----
    public Long getId()                        { return id; }
    public Student getStudent()                { return student; }
    public void    setStudent(Student s)       { this.student = s; }
    public Course  getCourse()                 { return course; }
    public void    setCourse(Course c)         { this.course = c; }
    public String  getSemester()               { return semester; }
    public void    setSemester(String s)       { this.semester = s; }
    public EnrollmentStatus getStatus()        { return status; }
    public void    setStatus(EnrollmentStatus s) { this.status = s; }
    public LocalDateTime getEnrolledAt()       { return enrolledAt; }
    public void    setEnrolledAt(LocalDateTime t) { this.enrolledAt = t; }
    public LocalDateTime getDroppedAt()        { return droppedAt; }
    public void    setDroppedAt(LocalDateTime t)  { this.droppedAt = t; }
}
