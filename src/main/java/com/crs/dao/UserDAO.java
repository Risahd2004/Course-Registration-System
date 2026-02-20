package com.crs.dao;

import com.crs.model.User;
import java.util.Optional;

public interface UserDAO extends GenericDAO<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
