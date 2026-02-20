package com.crs.service;

import com.crs.dao.AcademicRecordDAO;
import com.crs.dao.EnrollmentDAO;
import com.crs.dao.impl.AcademicRecordDAOImpl;
import com.crs.dao.impl.EnrollmentDAOImpl;
import com.crs.enums.EnrollmentStatus;
import com.crs.enums.Grade;
import com.crs.model.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class EnrollmentService {

    private final EnrollmentDAO    enrollmentDAO    = new EnrollmentDAOImpl();
    private final AcademicRecordDAO academicRecordDAO = new AcademicRecordDAOImpl();

    /**
     * Enroll a student in a course for a given semester.
     * Checks: capacity, duplicates, prerequisites.
     */
    public Enrollment enroll(Student student, Course course, String semester) {
        // Check already enrolled
        if (enrollmentDAO.existsByStudentAndCourseAndSemester(student, course, semester)) {
            throw new RuntimeException("Already enrolled in " + course.getCourseCode()
                    + " for semester " + semester);
        }
        // Check capacity
        if (!course.hasAvailableSeats()) {
            throw new RuntimeException("No available seats in " + course.getCourseCode());
        }
        // Check prerequisites
        for (Course prereq : course.getPrerequisites()) {
            if (!academicRecordDAO.hasCompletedCourse(student, prereq)) {
                throw new RuntimeException("Prerequisite not met: " + prereq.getCourseCode()
                        + " – " + prereq.getTitle());
            }
        }
        Enrollment enrollment = new Enrollment(student, course, semester);
        return enrollmentDAO.save(enrollment);
    }

    /**
     * Drop an enrolled course.
     */
    public Enrollment dropCourse(Student student, Course course, String semester) {
        Optional<Enrollment> opt =
                enrollmentDAO.findByStudentAndCourseAndSemester(student, course, semester);
        Enrollment enrollment = opt.orElseThrow(() ->
                new RuntimeException("No active enrollment found for this course and semester."));

        if (enrollment.getStatus() != EnrollmentStatus.ENROLLED) {
            throw new RuntimeException("Course is not currently enrolled.");
        }
        enrollment.setStatus(EnrollmentStatus.DROPPED);
        enrollment.setDroppedAt(LocalDateTime.now());
        return enrollmentDAO.update(enrollment);
    }

    /**
     * Assign a grade and create an academic record.
     */
    public AcademicRecord assignGrade(Student student, Course course, String semester, Grade grade) {
        Optional<Enrollment> opt =
                enrollmentDAO.findByStudentAndCourseAndSemester(student, course, semester);
        Enrollment enrollment = opt.orElseThrow(() ->
                new RuntimeException("Enrollment not found."));

        enrollment.setStatus(EnrollmentStatus.COMPLETED);
        enrollmentDAO.update(enrollment);

        AcademicRecord record = new AcademicRecord(student, course, semester, grade);
        return academicRecordDAO.save(record);
    }

    public List<Enrollment> getEnrollmentsByStudent(Student student) {
        return enrollmentDAO.findByStudent(student);
    }

    public List<Enrollment> getEnrollmentsByCourse(Course course) {
        return enrollmentDAO.findByCourse(course);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentDAO.findAll();
    }

    public List<AcademicRecord> getAcademicRecords(Student student) {
        return academicRecordDAO.findByStudent(student);
    }

    public List<AcademicRecord> getAllAcademicRecords() {
        return academicRecordDAO.findAll();
    }

    public double calculateGPA(Student student) {
        List<AcademicRecord> records = academicRecordDAO.findByStudent(student);
        if (records.isEmpty()) return 0.0;
        return records.stream()
                .mapToDouble(r -> r.getGrade().getGpa())
                .average()
                .orElse(0.0);
    }
}
