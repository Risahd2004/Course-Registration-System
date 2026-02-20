package com.crs.model;

import com.crs.enums.Grade;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Stores a student's final grade for a completed course.
 * Demonstrates: Association, Encapsulation
 */
@Entity
@Table(name = "academic_records",
       uniqueConstraints = @UniqueConstraint(columnNames = {"student_id", "course_id", "semester"}))
public class AcademicRecord {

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
    private String semester;

    @Enumerated(EnumType.STRING)
    private Grade grade;

    @Column(nullable = false, updatable = false)
    private LocalDateTime recordedAt;

    // ---- Constructors ----
    public AcademicRecord() {}

    public AcademicRecord(Student student, Course course, String semester, Grade grade) {
        this.student    = student;
        this.course     = course;
        this.semester   = semester;
        this.grade      = grade;
        this.recordedAt = LocalDateTime.now();
    }

    // ---- Getters & Setters ----
    public Long getId()                    { return id; }
    public Student getStudent()            { return student; }
    public void   setStudent(Student s)    { this.student = s; }
    public Course getCourse()              { return course; }
    public void   setCourse(Course c)      { this.course = c; }
    public String getSemester()            { return semester; }
    public void   setSemester(String s)    { this.semester = s; }
    public Grade  getGrade()               { return grade; }
    public void   setGrade(Grade g)        { this.grade = g; }
    public LocalDateTime getRecordedAt()   { return recordedAt; }
    public void setRecordedAt(LocalDateTime t) { this.recordedAt = t; }
}
