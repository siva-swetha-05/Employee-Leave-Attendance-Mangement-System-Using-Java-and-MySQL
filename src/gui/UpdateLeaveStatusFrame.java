
package gui;

import database.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateLeaveStatusFrame extends JFrame {

    private final Color navy = new Color(25, 45, 85);
    private final Color background = new Color(245, 247, 250);

    public UpdateLeaveStatusFrame() {

        setTitle("Update Leave Status");
        setSize(550, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JLabel heading = new JLabel("UPDATE LEAVE STATUS");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBorder(BorderFactory.createEmptyBorder(25, 10, 25, 10));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(navy);
        headerPanel.add(heading, BorderLayout.CENTER);

        // Form
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 15, 25));
        formPanel.setBackground(background);
        formPanel.setBorder(
            BorderFactory.createEmptyBorder(45, 40, 35, 40)
        );

        JTextField leaveIdField = new JTextField();

        String[] statuses = {
            "Pending",
            "Approved",
            "Rejected"
        };

        JComboBox<String> statusBox = new JComboBox<>(statuses);

        styleField(leaveIdField);

        statusBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusBox.setBackground(Color.WHITE);

        addFormRow(formPanel, "Leave ID:", leaveIdField);
        addFormRow(formPanel, "Select Status:", statusBox);

        // Buttons
        JButton updateButton = new JButton("Update Status");
        JButton backButton = new JButton("Back to Dashboard");

        styleButton(updateButton, navy, Color.WHITE);
        styleButton(backButton, new Color(220, 225, 235), navy);

        JPanel buttonPanel =
            new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));

        buttonPanel.setBackground(background);
        buttonPanel.add(updateButton);
        buttonPanel.add(backButton);

        // Update Leave Status
        updateButton.addActionListener(e -> {

            String idText = leaveIdField.getText().trim();

            if (idText.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Please enter Leave ID!"
                );
                return;
            }

            int leaveId;

            try {
                leaveId = Integer.parseInt(idText);

                if (leaveId <= 0) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Leave ID must be greater than zero!"
                    );
                    return;
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid Leave ID!"
                );
                return;
            }

            String status = (String) statusBox.getSelectedItem();

            String sql =
                "UPDATE LeaveDetails SET status = ? "
                + "WHERE leaveId = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, status);
                ps.setInt(2, leaveId);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Leave Status Updated Successfully!"
                    );

                    leaveIdField.setText("");

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Leave ID Not Found!"
                    );
                }

            } catch (SQLException ex) {

                if (ex.getSQLState() != null &&
                    ex.getSQLState().startsWith("08")) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed! Please try again.",
                        "Connection Error",
                        JOptionPane.ERROR_MESSAGE
                    );

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Unable to update leave status. Please try again.",
                        "Database Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }

                ex.printStackTrace();
            }
        });

        backButton.addActionListener(e -> {
            new Dashboard();
            dispose();
        });

        add(headerPanel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        getContentPane().setBackground(background);
        setVisible(true);
    }

    // Form label styling
    private void addFormRow(JPanel panel, String text, JComponent field) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(navy);

        panel.add(label);
        panel.add(field);
    }

    // Text field styling
    private void styleField(JTextField field) {

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(190, 200, 215)),
            BorderFactory.createEmptyBorder(7, 8, 7, 8)
        ));
    }

    // Button styling
    private void styleButton(JButton button, Color bg, Color fg) {

        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setBorder(
            BorderFactory.createEmptyBorder(12, 18, 12, 18)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
