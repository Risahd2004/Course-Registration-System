package com.crs.service;

import com.crs.dao.EnrollmentDAO;
import com.crs.dao.impl.EnrollmentDAOImpl;
import com.crs.enums.EnrollmentStatus;
import com.crs.model.Course;
import com.crs.model.Enrollment;
import com.crs.model.Student;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {

    private final EnrollmentDAO    enrollmentDAO    = new EnrollmentDAOImpl();
    private final CourseService    courseService    = new CourseService();
    private final EnrollmentService enrollmentService = new EnrollmentService();

    /** Returns enrollment count per course */
    public Map<Course, Long> getEnrollmentStatsByCourse() {
        List<Course> courses = courseService.getAllCourses();
        Map<Course, Long> stats = new LinkedHashMap<>();
        for (Course c : courses) {
            long count = enrollmentDAO.findByCourse(c).stream()
                    .filter(e -> e.getStatus() == EnrollmentStatus.ENROLLED)
                    .count();
            stats.put(c, count);
        }
        return stats;
    }

    /** Returns vacancy (available seats) per course */
    public Map<Course, Integer> getCourseVacancies() {
        List<Course> courses = courseService.getAllCourses();
        Map<Course, Integer> vacancies = new LinkedHashMap<>();
        for (Course c : courses) {
            vacancies.put(c, c.getAvailableSeats());
        }
        return vacancies;
    }

    /** Returns all enrolled students for a specific course */
    public List<Student> getEnrolledStudents(Course course) {
        return enrollmentDAO.findByCourse(course).stream()
                .filter(e -> e.getStatus() == EnrollmentStatus.ENROLLED)
                .map(Enrollment::getStudent)
                .collect(Collectors.toList());
    }

    /** Student schedule – all active enrollments for a student */
    public List<Enrollment> getStudentSchedule(Student student) {
        return enrollmentDAO.findByStudent(student).stream()
                .filter(e -> e.getStatus() == EnrollmentStatus.ENROLLED)
                .collect(Collectors.toList());
    }

    /** GPA report for all students */
    public Map<Student, Double> getGpaReport(List<Student> students) {
        Map<Student, Double> report = new LinkedHashMap<>();
        for (Student s : students) {
            report.put(s, enrollmentService.calculateGPA(s));
        }
        return report;
    }
}
