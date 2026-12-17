package org.example.repository;

import org.example.config.DatabaseConnection;
import org.example.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository implements Repository {
    @Override
    public void addUser(User user) throws SQLException {
        String insertSql = "INSERT INTO users (username, email, password, password_hash) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement prepStmt = conn.prepareStatement(insertSql);

            prepStmt.setString(1, user.getUsername());
            prepStmt.setString(2, user.getEmail());
            prepStmt.setString(3, user.getPassword());
            prepStmt.setString(4, user.getPassword_hash());

            prepStmt.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public User getUser(String identifier) throws SQLException {
        String selectSql = "SELECT * FROM users WHERE username = ? OR email = ? LIMIT 1";

        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement prepStmt = conn.prepareStatement(selectSql);

            prepStmt.setString(1, identifier);
            prepStmt.setString(2, identifier);

            try (ResultSet rs = prepStmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getString("username"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("password_hash")
                    );
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    private boolean exists(String sql, String value) throws SQLException {
        try (Connection conn = DatabaseConnection.getConnection()) {
            PreparedStatement prepStmt = conn.prepareStatement(sql);

            prepStmt.setString(1, value);

            try (ResultSet rs = prepStmt.executeQuery()) {
                return rs.next();
            }
            catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    @Override
    public boolean existsByUsername(String username) throws SQLException {
        String selectSql = "SELECT 1 FROM users WHERE username = ? LIMIT 1";

        return exists(selectSql, username);
    }

    @Override
    public boolean existsByEmail(String email) throws SQLException {
        String selectSql = "SELECT 1 FROM users WHERE email = ? LIMIT 1";

        return exists(selectSql, email);
    }
}