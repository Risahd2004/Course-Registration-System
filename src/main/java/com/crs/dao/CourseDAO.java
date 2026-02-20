package com.crs.dao;

import com.crs.model.Course;
import java.util.List;
import java.util.Optional;

public interface CourseDAO extends GenericDAO<Course, Long> {
    Optional<Course> findByCourseCode(String courseCode);
    List<Course> findByDepartment(String department);
    List<Course> searchByTitle(String keyword);
    boolean existsByCourseCode(String courseCode);
}
