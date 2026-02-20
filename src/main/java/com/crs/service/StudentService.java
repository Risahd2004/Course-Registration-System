package com.crs.service;

import com.crs.dao.UserDAO;
import com.crs.dao.impl.UserDAOImpl;
import com.crs.model.Student;
import com.crs.model.User;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StudentService {

    private final UserDAO userDAO = new UserDAOImpl();

    public List<Student> getAllStudents() {
        return userDAO.findAll().stream()
                .filter(u -> u instanceof Student)
                .map(u -> (Student) u)
                .collect(Collectors.toList());
    }

    public Optional<Student> findById(Long id) {
        Optional<User> user = userDAO.findById(id);
        return user.filter(u -> u instanceof Student).map(u -> (Student) u);
    }

    public Student updateStudent(Student student) {
        return (Student) userDAO.update(student);
    }

    public void deleteStudent(Student student) {
        userDAO.delete(student);
    }
}
