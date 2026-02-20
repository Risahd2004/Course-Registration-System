package com.crs.ui;

import com.crs.enums.Grade;
import com.crs.enums.UserRole;
import com.crs.model.*;
import com.crs.service.CourseService;
import com.crs.service.EnrollmentService;
import com.crs.service.StudentService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class EnrollmentController {

    @FXML private ComboBox<Student> studentCombo;
    @FXML private ComboBox<Course>  courseCombo;
    @FXML private TextField semesterField;
    @FXML private ComboBox<Grade>   gradeCombo;
    @FXML private Label statusLabel;

    @FXML private TableView<Enrollment>              enrollTable;
    @FXML private TableColumn<Enrollment, String>    colEnStudent;
    @FXML private TableColumn<Enrollment, String>    colEnCourse;
    @FXML private TableColumn<Enrollment, String>    colEnSemester;
    @FXML private TableColumn<Enrollment, String>    colEnStatus;

    private final EnrollmentService enrollmentService = new EnrollmentService();
    private final CourseService     courseService     = new CourseService();
    private final StudentService    studentService    = new StudentService();

    private User currentUser;

    @FXML
    public void initialize() {
        gradeCombo.setItems(FXCollections.observableArrayList(Grade.values()));

        colEnStudent.setCellValueFactory(cd ->
                new javafx.beans.property.SimpleStringProperty(
                        cd.getValue().getStudent().getFullName()));
        colEnCourse.setCellValueFactory(cd ->
                new javafx.beans.property.SimpleStringProperty(
                        cd.getValue().getCourse().getCourseCode()));
        colEnSemester.setCellValueFactory(new PropertyValueFactory<>("semester"));
        colEnStatus.setCellValueFactory(cd ->
                new javafx.beans.property.SimpleStringProperty(
                        cd.getValue().getStatus().name()));

        studentCombo.setItems(FXCollections.observableArrayList(studentService.getAllStudents()));
        courseCombo.setItems(FXCollections.observableArrayList(courseService.getAllCourses()));

        loadEnrollments();
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        // Pre-select student if logged in as student
        if (user.getRole() == UserRole.STUDENT) {
            studentService.findById(user.getId()).ifPresent(s -> {
                studentCombo.setValue(s);
                studentCombo.setDisable(true);
            });
        }
    }

    @FXML
    public void handleEnroll() {
        Student student = studentCombo.getValue();
        Course  course  = courseCombo.getValue();
        String  semester = semesterField.getText().trim();

        if (student == null || course == null || semester.isEmpty()) {
            status("Fill in student, course and semester.", true);
            return;
        }
        try {
            enrollmentService.enroll(student, course, semester);
            status("Enrolled successfully in " + course.getCourseCode(), false);
            loadEnrollments();
        } catch (Exception e) {
            status(e.getMessage(), true);
        }
    }

    @FXML
    public void handleDrop() {
        Student student  = studentCombo.getValue();
        Course  course   = courseCombo.getValue();
        String  semester = semesterField.getText().trim();

        if (student == null || course == null || semester.isEmpty()) {
            status("Fill in student, course and semester.", true);
            return;
        }
        try {
            enrollmentService.dropCourse(student, course, semester);
            status("Course dropped.", false);
            loadEnrollments();
        } catch (Exception e) {
            status(e.getMessage(), true);
        }
    }

    @FXML
    public void handleAssignGrade() {
        Student student  = studentCombo.getValue();
        Course  course   = courseCombo.getValue();
        String  semester = semesterField.getText().trim();
        Grade   grade    = gradeCombo.getValue();

        if (student == null || course == null || semester.isEmpty() || grade == null) {
            status("Fill all fields including grade.", true);
            return;
        }
        try {
            enrollmentService.assignGrade(student, course, semester, grade);
            status("Grade " + grade + " assigned to " + student.getFullName(), false);
            loadEnrollments();
        } catch (Exception e) {
            status(e.getMessage(), true);
        }
    }

    private void loadEnrollments() {
        List<Enrollment> list = (currentUser != null && currentUser.getRole() == UserRole.STUDENT)
                ? studentService.findById(currentUser.getId())
                        .map(enrollmentService::getEnrollmentsByStudent)
                        .orElse(List.of())
                : enrollmentService.getAllEnrollments();
        enrollTable.setItems(FXCollections.observableArrayList(list));
    }

    private void status(String msg, boolean error) {
        statusLabel.setText(msg);
        statusLabel.setStyle(error ? "-fx-text-fill: red;" : "-fx-text-fill: green;");
    }
}
