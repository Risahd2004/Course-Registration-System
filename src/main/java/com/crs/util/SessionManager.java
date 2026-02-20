package com.crs.util;

import com.crs.enums.UserRole;
import com.crs.model.User;

/**
 * Singleton that holds the currently authenticated user.
 */
public class SessionManager {

    private static SessionManager instance;
    private User currentUser;

    private SessionManager() {}

    public static SessionManager getInstance() {
        if (instance == null) {
            instance = new SessionManager();
        }
        return instance;
    }

    public User getCurrentUser()              { return currentUser; }
    public void  setCurrentUser(User user)    { this.currentUser = user; }
    public void  logout()                     { this.currentUser = null; }
    public boolean isLoggedIn()               { return currentUser != null; }
    public boolean hasRole(UserRole role)     { return isLoggedIn() && currentUser.getRole() == role; }
    public boolean isAdmin()                  { return hasRole(UserRole.ADMIN); }
    public boolean isFaculty()                { return hasRole(UserRole.FACULTY); }
    public boolean isStudent()                { return hasRole(UserRole.STUDENT); }
    public boolean isAdminOrFaculty()         { return isAdmin() || isFaculty(); }
}
