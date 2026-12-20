
package gui;

import database.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ApplyLeaveFrame extends JFrame {

    public ApplyLeaveFrame() {

        setTitle("Apply for Leave");
        setSize(600, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color navy = new Color(25, 42, 86);
        Color background = new Color(245, 247, 250);

        JLabel title = new JLabel(
            "APPLY FOR LEAVE",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(navy);
        title.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        JPanel panel = new JPanel(new GridLayout(6, 2, 15, 20));

        panel.setBackground(background);
        panel.setBorder(
            BorderFactory.createEmptyBorder(35, 45, 35, 45)
        );

        JTextField leaveId = new JTextField();
        JTextField employeeId = new JTextField();

        String[] leaveTypes = {
            "Casual Leave", "Sick Leave", "Earned Leave"
        };

        JComboBox<String> leaveType =
            new JComboBox<>(leaveTypes);

        JTextField startDate = new JTextField();
        JTextField endDate = new JTextField();

        JTextField[] fields = {
            leaveId, employeeId, startDate, endDate
        };

        for (JTextField field : fields) {
            field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        }

        leaveType.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        JLabel[] labels = {
            new JLabel("Leave ID:"),
            new JLabel("Employee ID:"),
            new JLabel("Leave Type:"),
            new JLabel("Start Date (YYYY-MM-DD):"),
            new JLabel("End Date (YYYY-MM-DD):")
        };

        for (JLabel label : labels) {
            label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        }

        JButton submitButton = new JButton("Submit Leave");
        JButton backButton = new JButton("Back to Dashboard");

        JButton[] buttons = {submitButton, backButton};

        for (JButton button : buttons) {
            button.setFont(new Font("Segoe UI", Font.BOLD, 13));
            button.setBackground(navy);
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        panel.add(labels[0]);
        panel.add(leaveId);
        panel.add(labels[1]);
        panel.add(employeeId);
        panel.add(labels[2]);
        panel.add(leaveType);
        panel.add(labels[3]);
        panel.add(startDate);
        panel.add(labels[4]);
        panel.add(endDate);
        panel.add(submitButton);
        panel.add(backButton);

        submitButton.addActionListener(e -> {

            String leaveIdText = leaveId.getText().trim();
            String employeeIdText = employeeId.getText().trim();
            String startText = startDate.getText().trim();
            String endText = endDate.getText().trim();

            if (leaveIdText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter Leave ID!");
                return;
            }

            int leaveIdValue;

            try {
                leaveIdValue = Integer.parseInt(leaveIdText);

                if (leaveIdValue <= 0) {
                    JOptionPane.showMessageDialog(this,
                        "Leave ID must be greater than zero!");
                    return;
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid Leave ID!");
                return;
            }

            if (employeeIdText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter Employee ID!");
                return;
            }

            int employeeIdValue;

            try {
                employeeIdValue = Integer.parseInt(employeeIdText);

                if (employeeIdValue <= 0) {
                    JOptionPane.showMessageDialog(this,
                        "Employee ID must be greater than zero!");
                    return;
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid Employee ID!");
                return;
            }

            if (startText.isEmpty() || endText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter both Start Date and End Date!");
                return;
            }

            try {
                LocalDate start = LocalDate.parse(startText);
                LocalDate end = LocalDate.parse(endText);

                if (end.isBefore(start)) {
                    JOptionPane.showMessageDialog(this,
                        "End Date cannot be before Start Date!");
                    return;
                }

            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter dates in YYYY-MM-DD format!");
                return;
            }

            String sql = "INSERT INTO LeaveDetails "
                + "(leaveId, employeeId, leaveType, startDate, "
                + "endDate, status) VALUES (?, ?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection()) {

                String checkSql =
                    "SELECT employeeId FROM Employee WHERE employeeId = ?";

                try (PreparedStatement checkPs =
                         con.prepareStatement(checkSql)) {

                    checkPs.setInt(1, employeeIdValue);

                    try (ResultSet rs = checkPs.executeQuery()) {

                        if (!rs.next()) {
                            JOptionPane.showMessageDialog(this,
                                "Employee ID does not exist!");
                            return;
                        }
                    }
                }

                try (PreparedStatement ps =
                         con.prepareStatement(sql)) {

                    ps.setInt(1, leaveIdValue);
                    ps.setInt(2, employeeIdValue);
                    ps.setString(3,
                        (String) leaveType.getSelectedItem());
                    ps.setString(4, startText);
                    ps.setString(5, endText);
                    ps.setString(6, "Pending");

                    int result = ps.executeUpdate();

                    if (result > 0) {
                        JOptionPane.showMessageDialog(this,
                            "Leave Applied Successfully!");

                        new Dashboard();
                        dispose();
                    }
                }

            } catch (SQLException ex) {

                if (ex.getErrorCode() == 1062) {

                    JOptionPane.showMessageDialog(this,
                        "This Leave ID already exists!");

                } else if (ex.getErrorCode() == 1452) {

                    JOptionPane.showMessageDialog(this,
                        "Employee ID does not exist!");

                } else if (ex.getSQLState() != null &&
                           ex.getSQLState().startsWith("08")) {

                    JOptionPane.showMessageDialog(this,
                        "Database connection failed! Please try again.");

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Unable to apply leave. Please try again.");
                }

                ex.printStackTrace();
            }
        });

        backButton.addActionListener(e -> {
            new Dashboard();
            dispose();
        });

        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        getContentPane().setBackground(background);

        setVisible(true);
    }
}
