package com.crs.ui;

import com.crs.model.Course;
import com.crs.service.CourseService;
import com.crs.service.ReportService;
import com.crs.service.StudentService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.Map;
import java.util.stream.Collectors;

public class ReportController {

    @FXML private TextArea reportArea;
    @FXML private ComboBox<Course> courseComboReport;

    private final ReportService   reportService   = new ReportService();
    private final CourseService   courseService   = new CourseService();
    private final StudentService  studentService  = new StudentService();

    @FXML
    public void initialize() {
        courseComboReport.setItems(FXCollections.observableArrayList(courseService.getAllCourses()));
    }

    @FXML
    public void generateEnrollmentReport() {
        StringBuilder sb = new StringBuilder("=== ENROLLMENT REPORT ===\n\n");
        Map<Course, Long> stats = reportService.getEnrollmentStatsByCourse();
        stats.forEach((course, count) ->
                sb.append(String.format("%-10s %-40s Enrolled: %d / %d   Vacancies: %d%n",
                        course.getCourseCode(),
                        course.getTitle(),
                        count,
                        course.getMaxEnrollment(),
                        course.getMaxEnrollment() - count)));
        reportArea.setText(sb.toString());
    }

    @FXML
    public void generateVacancyReport() {
        StringBuilder sb = new StringBuilder("=== VACANCY REPORT ===\n\n");
        reportService.getCourseVacancies().forEach((course, seats) ->
                sb.append(String.format("%-10s %-40s Available Seats: %d%n",
                        course.getCourseCode(), course.getTitle(), seats)));
        reportArea.setText(sb.toString());
    }

    @FXML
    public void generateStudentListReport() {
        Course selected = courseComboReport.getValue();
        if (selected == null) {
            reportArea.setText("Please select a course.");
            return;
        }
        StringBuilder sb = new StringBuilder(
                "=== ENROLLED STUDENTS: " + selected.getCourseCode() + " – " + selected.getTitle() + " ===\n\n");
        reportService.getEnrolledStudents(selected).forEach(s ->
                sb.append(String.format("%-15s %-30s %-20s%n",
                        s.getStudentId(), s.getFullName(), s.getProgram())));
        reportArea.setText(sb.toString());
    }

    @FXML
    public void generateGpaReport() {
        StringBuilder sb = new StringBuilder("=== GPA REPORT ===\n\n");
        reportService.getGpaReport(studentService.getAllStudents()).forEach((student, gpa) ->
                sb.append(String.format("%-15s %-30s GPA: %.2f%n",
                        student.getStudentId(), student.getFullName(), gpa)));
        reportArea.setText(sb.toString());
    }
}
