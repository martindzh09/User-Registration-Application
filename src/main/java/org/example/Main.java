
package org.example;

import org.example.repository.Repository;
import org.example.repository.UserRepository;

import org.example.service.AuthService;

import org.example.ui.LoginFrame;
import org.example.ui.UITheme;

import javax.swing.SwingUtilities;

public class Main {

    static void main(String[] args) {

        // Configure the visual theme before creating windows
        UITheme.setup();

        // Start the graphical application
        SwingUtilities.invokeLater(() -> {

            // Create repository
            Repository repository = new UserRepository();

            // Create authentication service
            AuthService authService =
                    new AuthService(repository);

            // Create login window
            LoginFrame loginFrame =
                    new LoginFrame(authService);

            loginFrame.setVisible(true);
        });
    }
}
