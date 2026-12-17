package org.example.repository;

import org.example.model.User;
import java.sql.SQLException;

public interface Repository {
    void addUser(User user) throws SQLException;
    User getUser(String identifier) throws SQLException;
    boolean existsByUsername(String username) throws SQLException;
    boolean existsByEmail(String email) throws SQLException;
}