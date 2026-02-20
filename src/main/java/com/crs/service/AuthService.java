package com.crs.service;

import com.crs.dao.UserDAO;
import com.crs.dao.impl.UserDAOImpl;
import com.crs.model.*;
import com.crs.util.PasswordUtil;
import com.crs.util.SessionManager;

import java.util.Optional;

public class AuthService {

    private final UserDAO userDAO = new UserDAOImpl();

    public User login(String username, String password) {
        Optional<User> userOpt = userDAO.findByUsername(username);
        if (userOpt.isEmpty()) {
            throw new RuntimeException("Invalid username or password.");
        }
        User user = userOpt.get();
        if (!PasswordUtil.verify(password, user.getPassword())) {
            throw new RuntimeException("Invalid username or password.");
        }
        SessionManager.getInstance().setCurrentUser(user);
        return user;
    }

    public void logout() {
        SessionManager.getInstance().logout();
    }

    public Student registerStudent(String username, String password, String fullName,
                                   String email, String studentId, String program,
                                   int year, String contact) {
        validateNewUser(username, email);
        Student s = new Student(username, PasswordUtil.hash(password), fullName, email, studentId, program);
        s.setYearOfStudy(year);
        s.setContactNumber(contact);
        userDAO.save(s);
        return s;
    }

    public Faculty registerFaculty(String username, String password, String fullName,
                                   String email, String facultyId, String department) {
        validateNewUser(username, email);
        Faculty f = new Faculty(username, PasswordUtil.hash(password), fullName, email, facultyId, department);
        userDAO.save(f);
        return f;
    }

    public Admin registerAdmin(String username, String password, String fullName,
                               String email, String adminId) {
        validateNewUser(username, email);
        Admin a = new Admin(username, PasswordUtil.hash(password), fullName, email, adminId);
        userDAO.save(a);
        return a;
    }

    private void validateNewUser(String username, String email) {
        if (userDAO.existsByUsername(username)) {
            throw new RuntimeException("Username already taken: " + username);
        }
        if (userDAO.existsByEmail(email)) {
            throw new RuntimeException("Email already registered: " + email);
        }
    }
}
