package com.crs.ui;

import com.crs.model.Course;
import com.crs.service.CourseService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class CourseController {

    @FXML private TableView<Course> courseTable;
    @FXML private TableColumn<Course, String> colCode;
    @FXML private TableColumn<Course, String> colTitle;
    @FXML private TableColumn<Course, String> colDept;
    @FXML private TableColumn<Course, Integer> colCredits;
    @FXML private TableColumn<Course, Integer> colMax;

    @FXML private TextField codeField;
    @FXML private TextField titleField;
    @FXML private TextField deptField;
    @FXML private TextField creditsField;
    @FXML private TextField maxField;
    @FXML private TextArea descField;
    @FXML private TextField searchField;
    @FXML private Label statusLabel;

    private final CourseService courseService = new CourseService();

    @FXML
    public void initialize() {
        colCode.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colDept.setCellValueFactory(new PropertyValueFactory<>("department"));
        colCredits.setCellValueFactory(new PropertyValueFactory<>("creditHours"));
        colMax.setCellValueFactory(new PropertyValueFactory<>("maxEnrollment"));

        courseTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, old, selected) -> { if (selected != null) populateForm(selected); });

        loadCourses();
    }

    @FXML
    public void handleAdd() {
        try {
            courseService.createCourse(
                    codeField.getText().trim(),
                    titleField.getText().trim(),
                    Integer.parseInt(creditsField.getText().trim()),
                    deptField.getText().trim(),
                    Integer.parseInt(maxField.getText().trim()),
                    descField.getText().trim()
            );
            status("Course added successfully.", false);
            clearForm();
            loadCourses();
        } catch (Exception e) {
            status(e.getMessage(), true);
        }
    }

    @FXML
    public void handleUpdate() {
        Course selected = courseTable.getSelectionModel().getSelectedItem();
        if (selected == null) { status("Select a course first.", true); return; }
        try {
            selected.setTitle(titleField.getText().trim());
            selected.setDepartment(deptField.getText().trim());
            selected.setCreditHours(Integer.parseInt(creditsField.getText().trim()));
            selected.setMaxEnrollment(Integer.parseInt(maxField.getText().trim()));
            selected.setDescription(descField.getText().trim());
            courseService.updateCourse(selected);
            status("Course updated.", false);
            loadCourses();
        } catch (Exception e) {
            status(e.getMessage(), true);
        }
    }

    @FXML
    public void handleDelete() {
        Course selected = courseTable.getSelectionModel().getSelectedItem();
        if (selected == null) { status("Select a course first.", true); return; }
        courseService.deleteCourse(selected);
        status("Course deleted.", false);
        clearForm();
        loadCourses();
    }

    @FXML
    public void handleSearch() {
        String kw = searchField.getText().trim();
        List<Course> results = kw.isEmpty()
                ? courseService.getAllCourses()
                : courseService.searchCourses(kw);
        courseTable.setItems(FXCollections.observableArrayList(results));
    }

    @FXML
    public void handleClear() { clearForm(); }

    private void loadCourses() {
        courseTable.setItems(FXCollections.observableArrayList(courseService.getAllCourses()));
    }

    private void populateForm(Course c) {
        codeField.setText(c.getCourseCode());
        titleField.setText(c.getTitle());
        deptField.setText(c.getDepartment());
        creditsField.setText(String.valueOf(c.getCreditHours()));
        maxField.setText(String.valueOf(c.getMaxEnrollment()));
        descField.setText(c.getDescription() != null ? c.getDescription() : "");
    }

    private void clearForm() {
        codeField.clear(); titleField.clear(); deptField.clear();
        creditsField.clear(); maxField.clear(); descField.clear();
        courseTable.getSelectionModel().clearSelection();
    }

    private void status(String msg, boolean error) {
        statusLabel.setText(msg);
        statusLabel.setStyle(error ? "-fx-text-fill: red;" : "-fx-text-fill: green;");
    }
}
