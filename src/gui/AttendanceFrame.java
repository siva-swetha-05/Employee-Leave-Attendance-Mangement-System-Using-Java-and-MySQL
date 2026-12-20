
package gui;

import database.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class AttendanceFrame extends JFrame {

    private final Color navy = new Color(25, 45, 85);
    private final Color background = new Color(245, 247, 250);

    public AttendanceFrame() {

        setTitle("Mark Employee Attendance");
        setSize(550, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JLabel heading = new JLabel("MARK EMPLOYEE ATTENDANCE");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBorder(BorderFactory.createEmptyBorder(25, 10, 25, 10));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(navy);
        headerPanel.add(heading, BorderLayout.CENTER);

        // Form
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 15, 20));
        formPanel.setBackground(background);
        formPanel.setBorder(
            BorderFactory.createEmptyBorder(35, 40, 25, 40)
        );

        JTextField employeeId = new JTextField();
        JTextField date = new JTextField();
        JTextField checkIn = new JTextField();
        JTextField checkOut = new JTextField();

        styleField(employeeId);
        styleField(date);
        styleField(checkIn);
        styleField(checkOut);

        addFormRow(formPanel, "Employee ID:", employeeId);
        addFormRow(formPanel, "Date (YYYY-MM-DD):", date);
        addFormRow(formPanel, "Check-In (HH:mm):", checkIn);
        addFormRow(formPanel, "Check-Out (HH:mm):", checkOut);

        // Buttons
        JButton saveButton = new JButton("Mark Attendance");
        JButton backButton = new JButton("Back to Dashboard");

        styleButton(saveButton, navy, Color.WHITE);
        styleButton(backButton, new Color(220, 225, 235), navy);

        JPanel buttonPanel =
            new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));

        buttonPanel.setBackground(background);
        buttonPanel.add(saveButton);
        buttonPanel.add(backButton);

        // Save Attendance
        saveButton.addActionListener(e -> {

            String idText = employeeId.getText().trim();
            String dateText = date.getText().trim();
            String inText = checkIn.getText().trim();
            String outText = checkOut.getText().trim();

            if (idText.isEmpty() || dateText.isEmpty()
                    || inText.isEmpty() || outText.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields!"
                );
                return;
            }

            int empId;

            try {
                empId = Integer.parseInt(idText);

                if (empId <= 0) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Employee ID must be greater than zero!"
                    );
                    return;
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid Employee ID!"
                );
                return;
            }

            try {

                LocalDate.parse(dateText);

                LocalTime inTime = LocalTime.parse(inText);
                LocalTime outTime = LocalTime.parse(outText);

                if (!outTime.isAfter(inTime)) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Check-Out must be later than Check-In!"
                    );
                    return;
                }

            } catch (DateTimeParseException ex) {

                JOptionPane.showMessageDialog(
                    this,
                    "Use Date: YYYY-MM-DD and Time: HH:mm!"
                );
                return;
            }

            String sql = "INSERT INTO Attendance "
                + "(employeeId, attendanceDate, checkIn, "
                + "checkOut, status) VALUES (?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection()) {

                // Check Employee ID
                String checkSql =
                    "SELECT employeeId FROM Employee WHERE employeeId = ?";

                try (PreparedStatement checkPs =
                         con.prepareStatement(checkSql)) {

                    checkPs.setInt(1, empId);

                    try (ResultSet rs = checkPs.executeQuery()) {

                        if (!rs.next()) {
                            JOptionPane.showMessageDialog(
                                this,
                                "Employee ID does not exist!"
                            );
                            return;
                        }
                    }
                }

                // Insert Attendance
                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, empId);
                    ps.setString(2, dateText);
                    ps.setString(3, inText);
                    ps.setString(4, outText);
                    ps.setString(5, "Present");

                    ps.executeUpdate();
                }

                JOptionPane.showMessageDialog(
                    this,
                    "Attendance Marked Successfully!"
                );

                new Dashboard();
                dispose();

            } catch (SQLException ex) {

                if (ex.getErrorCode() == 1452) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Employee ID does not exist!"
                    );

                } else if (ex.getSQLState() != null &&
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
                        "Unable to mark attendance. Please try again.",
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

    // Form label and field styling
    private void addFormRow(JPanel panel, String text, JTextField field) {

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
