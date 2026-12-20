
package gui;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final Color navy = new Color(25, 42, 86);
    private final Color background = new Color(245, 247, 250);

    public LoginFrame() {

        setTitle("Employee Management System - Login");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(background);

        // Header
        JPanel header = new JPanel(new GridLayout(2, 1, 5, 5));
        header.setBackground(navy);
        header.setBorder(
            BorderFactory.createEmptyBorder(25, 20, 25, 20)
        );

        JLabel title = new JLabel(
            "EMPLOYEE MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Segoe UI", Font.BOLD, 21));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Login to continue",
            SwingConstants.CENTER
        );

        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(Color.LIGHT_GRAY);

        header.add(title);
        header.add(subtitle);

        // Login form
        JPanel form = new JPanel(new GridLayout(5, 2, 12, 18));
        form.setBackground(background);
        form.setBorder(
            BorderFactory.createEmptyBorder(35, 45, 35, 45)
        );

        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");

        userLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        passLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();

        username.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        password.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBackground(background);

        JButton loginButton = new JButton("Login");
        JButton exitButton = new JButton("Exit");

        loginButton.setBackground(navy);
        loginButton.setForeground(Color.WHITE);

        exitButton.setBackground(new Color(220, 70, 70));
        exitButton.setForeground(Color.WHITE);

        JButton[] buttons = {loginButton, exitButton};

        for (JButton button : buttons) {
            button.setFont(new Font("Segoe UI", Font.BOLD, 14));
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        // Add components
        form.add(userLabel);
        form.add(username);

        form.add(passLabel);
        form.add(password);

        form.add(new JLabel(""));
        form.add(showPassword);

        form.add(loginButton);
        form.add(exitButton);

        // Show / Hide password
        char defaultEchoChar = password.getEchoChar();

        showPassword.addActionListener(e -> {

            if (showPassword.isSelected()) {
                password.setEchoChar((char) 0);
            } else {
                password.setEchoChar(defaultEchoChar);
            }
        });

        // Login functionality
        loginButton.addActionListener(e -> {

            String user = username.getText().trim();
            String pass = new String(password.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter Username and Password!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (user.equals("admin") && pass.equals("admin123")) {

                JOptionPane.showMessageDialog(
                    this,
                    "Login Successful!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );

                new Dashboard();
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
                );

                password.setText("");
                password.requestFocusInWindow();
            }
        });

        // Exit functionality
        exitButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit Confirmation",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        // Enter key login support
        getRootPane().setDefaultButton(loginButton);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(form, BorderLayout.CENTER);

        add(mainPanel);

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(LoginFrame::new);
    }
}
