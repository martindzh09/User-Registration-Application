package org.example.service;

import org.example.model.User;
import org.example.repository.Repository;
import at.favre.lib.crypto.bcrypt.BCrypt;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.Locale;

public class AuthService {
    private final Repository repository;

    private static final int BCRYPT_COST = 12;
    private static final int BCRYPT_MAX_BYTES = 72;

    public AuthService(Repository repository) {
        this.repository = repository;
    }

    public RegistrationResult registerUser(String username, String email, String password) throws SQLException {
        if (username == null || username.isBlank() ||
            email == null || email.isBlank() || password == null || password.isBlank()) {

            System.out.println("Username or email or password is null or blank!");
            return RegistrationResult.INVALID_INPUT;
        }

        username = username.trim();
        email = email.trim().toLowerCase(Locale.ROOT);

        if (password.getBytes(StandardCharsets.UTF_8).length > BCRYPT_MAX_BYTES) {
            System.out.println("Password too long!");
            return RegistrationResult.INVALID_INPUT;
        }

        if (repository.existsByUsername(username)) {
            System.out.println("Username already exists!");
            return RegistrationResult.USERNAME_ALREADY_EXISTS;
        }

        if (repository.existsByEmail(email)) {
            System.out.println("Email already exists!");
            return RegistrationResult.EMAIL_ALREADY_EXISTS;
        }

        String passwordHash = hashPassword(password);

        User user = new User(username, email, password, passwordHash);
        repository.addUser(user);

        System.out.println("User registered successfully!");
        return RegistrationResult.SUCCESS;
    }

    public User login(String identifier, String password) throws SQLException {
        if (identifier == null || identifier.isBlank() || password == null || password.isBlank()) {
            return null;
        }

        String searchIdentifier = identifier.trim();

        if (searchIdentifier.contains("@")) {
            searchIdentifier = searchIdentifier.toLowerCase(Locale.ROOT);
        }

        User user = repository.getUser(searchIdentifier);

        if (user == null) {
            System.out.println("User not found!");
            return null;
        }

        String storedHash = user.getPassword_hash();

        if (verifyPassword(password, storedHash)) {
            System.out.println("Password verification " + verifyPassword(password, storedHash));
            return user;
        }

        return null;
    }

    private String hashPassword(String password) {
        return BCrypt.withDefaults().hashToString(BCRYPT_COST, password.toCharArray());
    }

    private boolean verifyPassword(String password, String storedHash) {
        return BCrypt.verifyer().verify(password.toCharArray(), storedHash).verified;
    }
}