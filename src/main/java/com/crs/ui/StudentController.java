package com.crs.ui;

import com.crs.model.Student;
import com.crs.service.AuthService;
import com.crs.service.StudentService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentController {

    @FXML private TableView<Student> studentTable;
    @FXML private TableColumn<Student, String> colStudentId;
    @FXML private TableColumn<Student, String> colName;
    @FXML private TableColumn<Student, String> colProgram;
    @FXML private TableColumn<Student, Integer> colYear;
    @FXML private TableColumn<Student, String> colEmail;
    @FXML private TableColumn<Student, String> colContact;

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField fullNameField;
    @FXML private TextField emailField;
    @FXML private TextField studentIdField;
    @FXML private TextField programField;
    @FXML private TextField yearField;
    @FXML private TextField contactField;
    @FXML private Label statusLabel;

    private final StudentService studentService = new StudentService();
    private final AuthService    authService    = new AuthService();

    @FXML
    public void initialize() {
        colStudentId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        colProgram.setCellValueFactory(new PropertyValueFactory<>("program"));
        colYear.setCellValueFactory(new PropertyValueFactory<>("yearOfStudy"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colContact.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));

        studentTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, old, s) -> { if (s != null) populateForm(s); });

        loadStudents();
    }

    @FXML
    public void handleAdd() {
        try {
            authService.registerStudent(
                    usernameField.getText().trim(),
                    passwordField.getText(),
                    fullNameField.getText().trim(),
                    emailField.getText().trim(),
                    studentIdField.getText().trim(),
                    programField.getText().trim(),
                    Integer.parseInt(yearField.getText().trim()),
                    contactField.getText().trim()
            );
            status("Student registered successfully.", false);
            clearForm();
            loadStudents();
        } catch (Exception e) {
            status(e.getMessage(), true);
        }
    }

    @FXML
    public void handleUpdate() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected == null) { status("Select a student first.", true); return; }
        try {
            selected.setFullName(fullNameField.getText().trim());
            selected.setProgram(programField.getText().trim());
            selected.setYearOfStudy(Integer.parseInt(yearField.getText().trim()));
            selected.setContactNumber(contactField.getText().trim());
            studentService.updateStudent(selected);
            status("Student updated.", false);
            loadStudents();
        } catch (Exception e) {
            status(e.getMessage(), true);
        }
    }

    @FXML
    public void handleDelete() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected == null) { status("Select a student first.", true); return; }
        studentService.deleteStudent(selected);
        status("Student removed.", false);
        clearForm();
        loadStudents();
    }

    private void loadStudents() {
        studentTable.setItems(FXCollections.observableArrayList(studentService.getAllStudents()));
    }

    private void populateForm(Student s) {
        studentIdField.setText(s.getStudentId());
        fullNameField.setText(s.getFullName());
        emailField.setText(s.getEmail());
        programField.setText(s.getProgram());
        yearField.setText(String.valueOf(s.getYearOfStudy()));
        contactField.setText(s.getContactNumber() != null ? s.getContactNumber() : "");
    }

    private void clearForm() {
        usernameField.clear(); passwordField.clear(); fullNameField.clear();
        emailField.clear(); studentIdField.clear(); programField.clear();
        yearField.clear(); contactField.clear();
        studentTable.getSelectionModel().clearSelection();
    }

    private void status(String msg, boolean error) {
        statusLabel.setText(msg);
        statusLabel.setStyle(error ? "-fx-text-fill: red;" : "-fx-text-fill: green;");
    }
}
