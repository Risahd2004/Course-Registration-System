package com.crs.service;

import com.crs.dao.CourseDAO;
import com.crs.dao.impl.CourseDAOImpl;
import com.crs.model.Course;

import java.util.List;
import java.util.Optional;

public class CourseService {

    private final CourseDAO courseDAO = new CourseDAOImpl();

    public Course createCourse(String code, String title, int credits,
                               String department, int maxEnrollment, String description) {
        if (courseDAO.existsByCourseCode(code)) {
            throw new RuntimeException("Course code already exists: " + code);
        }
        Course course = new Course(code, title, credits, department, maxEnrollment);
        course.setDescription(description);
        return courseDAO.save(course);
    }

    public Course updateCourse(Course course) {
        return courseDAO.update(course);
    }

    public void deleteCourse(Course course) {
        courseDAO.delete(course);
    }

    public Optional<Course> findById(Long id) {
        return courseDAO.findById(id);
    }

    public Optional<Course> findByCourseCode(String code) {
        return courseDAO.findByCourseCode(code);
    }

    public List<Course> getAllCourses() {
        return courseDAO.findAll();
    }

    public List<Course> searchCourses(String keyword) {
        return courseDAO.searchByTitle(keyword);
    }

    public List<Course> getCoursesByDepartment(String department) {
        return courseDAO.findByDepartment(department);
    }

    public void addPrerequisite(Course course, Course prerequisite) {
        if (course.getId().equals(prerequisite.getId())) {
            throw new RuntimeException("A course cannot be its own prerequisite.");
        }
        course.getPrerequisites().add(prerequisite);
        courseDAO.update(course);
    }

    public void removePrerequisite(Course course, Course prerequisite) {
        course.getPrerequisites().remove(prerequisite);
        courseDAO.update(course);
    }
}
