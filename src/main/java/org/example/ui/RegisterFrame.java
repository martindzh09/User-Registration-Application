package org.example.ui;

import org.example.service.AuthService;
import org.example.service.RegistrationResult;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;

public class RegisterFrame extends JFrame {

    private final AuthService authService;
    private final Runnable returnToLogin;

    private JTextField usernameField;
    private JTextField emailField;

    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    private JButton registerButton;
    private JButton backButton;


    public RegisterFrame(
            AuthService authService,
            Runnable returnToLogin
    ) {

        super("Create Account");

        this.authService = authService;
        this.returnToLogin = returnToLogin;

        setSize(600, 690);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLocationRelativeTo(null);
        setResizable(false);

        initializeComponents();


        // Return to log in if the user closes this window

        addWindowListener(new java.awt.event.WindowAdapter() {

            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {

                RegisterFrame.this.returnToLogin.run();
            }
        });
    }

    private void initializeComponents() {
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(UITheme.BACKGROUND);

        JPanel card = UITheme.createCard();
        card.setPreferredSize(new Dimension(430, 565));

        JLabel heading =
                UITheme.createHeading("Create Account");

        JLabel subtitle =
                UITheme.createSubtitle("Join our community");

        usernameField =
                UITheme.createTextField("Username");

        emailField =
                UITheme.createTextField("Email Address");

        passwordField =
                UITheme.createPasswordField("Password");

        confirmPasswordField =
                UITheme.createPasswordField("Confirm Password");

        registerButton =
                UITheme.createPrimaryButton("Sign Up");

        backButton =
                UITheme.createSecondaryButton("Back to Login");

        card.add(heading);
        card.add(Box.createVerticalStrut(8));

        card.add(subtitle);
        card.add(Box.createVerticalStrut(28));

        card.add(usernameField);
        card.add(Box.createVerticalStrut(13));

        card.add(emailField);
        card.add(Box.createVerticalStrut(13));

        card.add(passwordField);
        card.add(Box.createVerticalStrut(13));

        card.add(confirmPasswordField);
        card.add(Box.createVerticalStrut(23));

        card.add(registerButton);
        card.add(Box.createVerticalStrut(15));

        card.add(backButton);

        background.add(card);

        setContentPane(background);

        registerButton.addActionListener(
                _ -> attemptRegistration()
        );

        backButton.addActionListener(
                _ -> goBack()
        );
    }

    private void attemptRegistration() {

        String username = usernameField.getText().trim();

        String email = emailField.getText().trim();

        char[] password = passwordField.getPassword();

        char[] confirmation = confirmPasswordField.getPassword();


        if (username.isBlank() || email.isBlank()
                || password.length == 0
                || confirmation.length == 0) {

            Arrays.fill(password, '\0');
            Arrays.fill(confirmation, '\0');

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields."
            );

            return;
        }

        if (!Arrays.equals(password, confirmation)) {

            Arrays.fill(password, '\0');
            Arrays.fill(confirmation, '\0');

            confirmPasswordField.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    "Passwords do not match.",
                    "Registration error",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String passwordString = new String(password);

        Arrays.fill(password, '\0');
        Arrays.fill(confirmation, '\0');

        setBusy(true);

        SwingWorker<RegistrationResult, Void> worker =
                new SwingWorker<>() {

                    @Override
                    protected RegistrationResult doInBackground() throws Exception {
                        return authService.registerUser(
                                username,
                                email,
                                passwordString
                        );
                    }

                    @Override
                    protected void done() {
                        setBusy(false);

                        passwordField.setText("");
                        confirmPasswordField.setText("");

                        try {

                            RegistrationResult result = get();

                            switch (result) {

                                case SUCCESS -> {

                                    JOptionPane.showMessageDialog(
                                            RegisterFrame.this,
                                            "Your account has been created!"
                                    );

                                    goBack();
                                }

                                case USERNAME_ALREADY_EXISTS ->

                                        JOptionPane.showMessageDialog(
                                                RegisterFrame.this,
                                                "Username already exists."
                                        );

                                case EMAIL_ALREADY_EXISTS ->

                                        JOptionPane.showMessageDialog(
                                                RegisterFrame.this,
                                                "Email is already registered."
                                        );

                                case INVALID_INPUT ->

                                        JOptionPane.showMessageDialog(
                                                RegisterFrame.this,
                                                "Please check your information."
                                        );
                            }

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


    private void goBack() {

        dispose();

        returnToLogin.run();
    }


    private void setBusy(boolean busy) {
        usernameField.setEnabled(!busy);
        emailField.setEnabled(!busy);

        passwordField.setEnabled(!busy);
        confirmPasswordField.setEnabled(!busy);

        registerButton.setEnabled(!busy);
        backButton.setEnabled(!busy);

        registerButton.setText(
                busy ? "Creating account..." : "Sign Up"
        );
    }


    private void showError(Throwable error) {
        error.printStackTrace();

        JOptionPane.showMessageDialog(
                this,
                "Registration could not be completed. "
                        + "Check the database connection.",
                "Application error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}