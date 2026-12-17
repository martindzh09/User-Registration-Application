
package org.example.ui;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public final class UITheme {

    // Color palette

    public static final Color BACKGROUND =
            new Color(243, 245, 250);

    public static final Color SURFACE =
            Color.WHITE;

    public static final Color PRIMARY =
            new Color(101, 120, 189);

    public static final Color ACCENT =
            new Color(155, 139, 191);

    public static final Color TEXT =
            new Color(43, 48, 69);

    public static final Color MUTED =
            new Color(125, 130, 148);

    public static final Color BORDER =
            new Color(221, 225, 235);


    // Fonts

    public static final Font HEADING =
            new Font("Serif", Font.BOLD, 30);

    public static final Font SUBHEADING =
            new Font("Segoe UI", Font.PLAIN, 17);

    public static final Font BODY =
            new Font("Segoe UI", Font.PLAIN, 14);


    private UITheme() {}


    // Initialize FlatLaf

    public static void setup() {

        FlatLightLaf.setup();

        UIManager.put("defaultFont", BODY);

        UIManager.put("Component.arc", 12);
        UIManager.put("Button.arc", 16);
        UIManager.put("TextComponent.arc", 12);

        UIManager.put("Component.focusWidth", 1);
        UIManager.put("Component.focusColor", PRIMARY);
        UIManager.put("Component.borderColor", BORDER);
    }


    // Create a common white form panel

    public static JPanel createCard() {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setBackground(SURFACE);

        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER, 1, true),
                        new EmptyBorder(30, 30, 30, 30)
                )
        );

        return panel;
    }


    // Create a heading
    public static JLabel createHeading(String text) {

        JLabel label = new JLabel(text);

        label.setFont(HEADING);
        label.setForeground(TEXT);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        return label;
    }

    // Create a subtitle
    public static JLabel createSubtitle(String text) {

        JLabel label = new JLabel(text);

        label.setFont(SUBHEADING);
        label.setForeground(MUTED);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        return label;
    }

    // Create a text field
    public static JTextField createTextField(String placeholder) {

        JTextField field = new JTextField();

        field.putClientProperty(
                "JTextField.placeholderText", placeholder
        );

        field.putClientProperty(
                "JComponent.roundRect", true
        );

        styleField(field);

        return field;
    }


    // Create a password field

    public static JPasswordField createPasswordField(
            String placeholder
    ) {

        JPasswordField field = new JPasswordField();

        field.putClientProperty(
                "JTextField.placeholderText", placeholder
        );

        field.putClientProperty(
                "JComponent.roundRect", true
        );

        styleField(field);

        return field;
    }


    // Common input styling

    private static void styleField(JTextField field) {

        field.setFont(BODY);
        field.setForeground(TEXT);
        field.setBackground(SURFACE);

        field.setPreferredSize(new Dimension(350, 45));
        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );
    }


    // Create primary button

    public static JButton createPrimaryButton(String text) {

        JButton button = new JButton(text);

        button.setFont(SUBHEADING);
        button.setBackground(PRIMARY);
        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.putClientProperty(
                "JButton.buttonType", "roundRect"
        );

        button.setPreferredSize(new Dimension(350, 48));
        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 48)
        );

        return button;
    }


    // Create secondary button

    public static JButton createSecondaryButton(String text) {

        JButton button = new JButton(text);

        button.setFont(BODY);
        button.setBackground(SURFACE);
        button.setForeground(ACCENT);

        button.setFocusPainted(false);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.putClientProperty(
                "JButton.buttonType", "roundRect"
        );

        button.setPreferredSize(new Dimension(350, 45));
        button.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
        );

        return button;
    }
}
