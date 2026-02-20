package com.crs.dao;

import com.crs.model.AcademicRecord;
import com.crs.model.Course;
import com.crs.model.Student;
import java.util.List;

public interface AcademicRecordDAO extends GenericDAO<AcademicRecord, Long> {
    List<AcademicRecord> findByStudent(Student student);
    List<AcademicRecord> findByCourse(Course course);
    List<AcademicRecord> findByStudentAndSemester(Student student, String semester);
    boolean hasCompletedCourse(Student student, Course course);
}
