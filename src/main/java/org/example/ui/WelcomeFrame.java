
package org.example.ui;

import org.example.model.User;

import javax.swing.*;
import java.awt.*;

public class WelcomeFrame extends JFrame {

    private final User user;
    private final Runnable logoutAction;

    private boolean loggedOut = false;


    public WelcomeFrame(User user, Runnable logoutAction) {

        super("Welcome");

        this.user = user;
        this.logoutAction = logoutAction;

        setSize(600, 430);

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        setLocationRelativeTo(null);
        setResizable(false);

        initializeComponents();


        addWindowListener(new java.awt.event.WindowAdapter() {

            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                logout();
            }
        });
    }


    private void initializeComponents() {
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(UITheme.BACKGROUND);

        JPanel card = UITheme.createCard();
        card.setPreferredSize(new Dimension(440, 310));

        JLabel heading = UITheme.createHeading(
                "Welcome, " + user.getUsername() + "!"
        );

        JLabel subtitle = UITheme.createSubtitle(
                "You are successfully logged in."
        );

        JButton logoutButton =
                UITheme.createPrimaryButton("Log Out");

        card.add(Box.createVerticalStrut(45));

        card.add(heading);
        card.add(Box.createVerticalStrut(20));

        card.add(subtitle);
        card.add(Box.createVerticalStrut(35));

        card.add(logoutButton);

        background.add(card);

        setContentPane(background);

        logoutButton.addActionListener(_ -> logout());
    }


    private void logout() {
        if (loggedOut) {
            return;
        }

        loggedOut = true;

        dispose();

        logoutAction.run();
    }
}