package com.crs.dao;

import com.crs.enums.EnrollmentStatus;
import com.crs.model.Course;
import com.crs.model.Enrollment;
import com.crs.model.Student;
import java.util.List;
import java.util.Optional;

public interface EnrollmentDAO extends GenericDAO<Enrollment, Long> {
    List<Enrollment> findByStudent(Student student);
    List<Enrollment> findByCourse(Course course);
    List<Enrollment> findByStudentAndSemester(Student student, String semester);
    List<Enrollment> findByStatus(EnrollmentStatus status);
    Optional<Enrollment> findByStudentAndCourseAndSemester(Student student, Course course, String semester);
    boolean existsByStudentAndCourseAndSemester(Student student, Course course, String semester);
}
