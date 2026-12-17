package org.example.ui;

import org.example.model.User;
import org.example.service.AuthService;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.ExecutionException;

public class LoginFrame extends JFrame {

    private final AuthService authService;

    private JTextField identifierField;
    private JPasswordField passwordField;

    private JButton loginButton;
    private JButton registerButton;


    public LoginFrame(AuthService authService) {

        super("User Authentication - Sign In");

        this.authService = authService;

        setSize(600, 540);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);
        setResizable(false);

        initializeComponents();
    }


    private void initializeComponents() {

        JPanel background = new JPanel(new GridBagLayout());

        background.setBackground(UITheme.BACKGROUND);


        JPanel card = UITheme.createCard();

        card.setPreferredSize(new Dimension(430, 410));


        JLabel heading =
                UITheme.createHeading("Welcome back!");

        JLabel subtitle =
                UITheme.createSubtitle("Sign in to continue");

        identifierField =
                UITheme.createTextField("Username or Email");

        passwordField =
                UITheme.createPasswordField("Password");

        loginButton =
                UITheme.createPrimaryButton("Sign In");

        registerButton =
                UITheme.createSecondaryButton("Create Account");

        card.add(heading);
        card.add(Box.createVerticalStrut(8));

        card.add(subtitle);
        card.add(Box.createVerticalStrut(35));

        card.add(identifierField);
        card.add(Box.createVerticalStrut(15));

        card.add(passwordField);
        card.add(Box.createVerticalStrut(25));

        card.add(loginButton);
        card.add(Box.createVerticalStrut(15));

        JLabel separator = new JLabel("or");

        separator.setForeground(UITheme.MUTED);
        separator.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(separator);
        card.add(Box.createVerticalStrut(15));

        card.add(registerButton);

        background.add(card);

        setContentPane(background);

        // Button actions
        loginButton.addActionListener(_ -> attemptLogin());
        registerButton.addActionListener(_ -> openRegister());
        getRootPane().setDefaultButton(loginButton);
    }


    // Authentication
    private void attemptLogin() {
        String identifier = identifierField.getText().trim();
        char[] enteredPassword = passwordField.getPassword();

        if (identifier.isBlank() || enteredPassword.length == 0) {
            java.util.Arrays.fill(enteredPassword, '\0');

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
            );

            return;
        }

        String password = new String(enteredPassword);
        java.util.Arrays.fill(enteredPassword, '\0');

        setBusy(true);

        SwingWorker<User, Void> worker = new SwingWorker<>() {

            @Override
            protected User doInBackground() throws Exception {
                return authService.login(identifier, password);
            }

            @Override
            protected void done() {
                setBusy(false);
                passwordField.setText("");

                try {
                    User user = get();
                    System.out.println("Returned user: " + user);

                    if (user == null) {
                        JOptionPane.showMessageDialog(
                                LoginFrame.this,
                                "Incorrect username/email or password.",
                                "Login failed",
                                JOptionPane.ERROR_MESSAGE
                        );

                        return;
                    }

                    // Successful login
                    setVisible(false);

                    WelcomeFrame welcome = new WelcomeFrame(
                            user,
                            LoginFrame.this::returnToLogin
                    );

                    welcome.setVisible(true);


                } catch (InterruptedException ex) {

                    Thread.currentThread().interrupt();
                    showError(ex);

                } catch (ExecutionException ex) {

                    showError(ex.getCause());
                }
            }
        };

        worker.execute();
    }


    private void openRegister() {

        setVisible(false);

        RegisterFrame register = new RegisterFrame(
                authService,
                this::returnToLogin
        );

        register.setVisible(true);
    }


    private void returnToLogin() {

        passwordField.setText("");

        setVisible(true);
        requestFocus();
    }


    private void setBusy(boolean busy) {

        identifierField.setEnabled(!busy);
        passwordField.setEnabled(!busy);

        loginButton.setEnabled(!busy);
        registerButton.setEnabled(!busy);

        loginButton.setText(
                busy ? "Signing in..." : "Sign In"
        );
    }

    private void showError(Throwable error) {
        error.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "The operation could not be completed. "
                        + "Check the database connection.",
                "Application error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}