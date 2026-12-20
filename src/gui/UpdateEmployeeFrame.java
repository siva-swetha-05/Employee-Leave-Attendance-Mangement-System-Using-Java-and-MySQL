
package gui;

import database.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdateEmployeeFrame extends JFrame {

    public UpdateEmployeeFrame() {

        setTitle("Update Employee Details");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color navy = new Color(25, 42, 86);
        Color background = new Color(245, 247, 250);

        JLabel title = new JLabel(
            "UPDATE EMPLOYEE DETAILS",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(navy);
        title.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        JPanel panel = new JPanel(new GridLayout(5, 2, 15, 20));

        panel.setBackground(background);
        panel.setBorder(
            BorderFactory.createEmptyBorder(35, 45, 35, 45)
        );

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField deptField = new JTextField();
        JTextField emailField = new JTextField();

        JTextField[] fields = {
            idField, nameField, deptField, emailField
        };

        for (JTextField field : fields) {
            field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        }

        JLabel[] labels = {
            new JLabel("Employee ID:"),
            new JLabel("New Employee Name:"),
            new JLabel("New Department:"),
            new JLabel("New Email:")
        };

        for (JLabel label : labels) {
            label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        }

        JButton updateButton = new JButton("Update Employee");
        JButton backButton = new JButton("Back to Dashboard");

        JButton[] buttons = {updateButton, backButton};

        for (JButton button : buttons) {
            button.setFont(new Font("Segoe UI", Font.BOLD, 13));
            button.setBackground(navy);
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        panel.add(labels[0]);
        panel.add(idField);
        panel.add(labels[1]);
        panel.add(nameField);
        panel.add(labels[2]);
        panel.add(deptField);
        panel.add(labels[3]);
        panel.add(emailField);
        panel.add(updateButton);
        panel.add(backButton);

        updateButton.addActionListener(e -> {

            String idText = idField.getText().trim();
            String name = nameField.getText().trim();
            String department = deptField.getText().trim();
            String email = emailField.getText().trim();

            if (idText.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter Employee ID!");
                return;
            }

            int employeeId;

            try {
                employeeId = Integer.parseInt(idText);

                if (employeeId <= 0) {
                    JOptionPane.showMessageDialog(this,
                        "Employee ID must be greater than zero!");
                    return;
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid Employee ID!");
                return;
            }

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter Employee Name!");
                return;
            }

            if (department.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter Department!");
                return;
            }

            if (email.isEmpty() || !email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

                JOptionPane.showMessageDialog(this,
                    "Please enter a valid Email Address!");
                return;
            }

            String checkSql =
                "SELECT employeeId FROM Employee WHERE employeeId = ?";

            String updateSql =
                "UPDATE Employee SET employeeName=?, "
                + "department=?, email=? WHERE employeeId=?";

            try (Connection con = DBConnection.getConnection()) {

                // Check Employee existence
                try (PreparedStatement checkPs =
                         con.prepareStatement(checkSql)) {

                    checkPs.setInt(1, employeeId);

                    try (ResultSet rs = checkPs.executeQuery()) {

                        if (!rs.next()) {
                            JOptionPane.showMessageDialog(this,
                                "Employee ID Not Found!");
                            return;
                        }
                    }
                }

                // Update Employee
                try (PreparedStatement ps =
                         con.prepareStatement(updateSql)) {

                    ps.setString(1, name);
                    ps.setString(2, department);
                    ps.setString(3, email);
                    ps.setInt(4, employeeId);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        JOptionPane.showMessageDialog(this,
                            "Employee Updated Successfully!");
                    } else {
                        JOptionPane.showMessageDialog(this,
                            "No employee details were updated.");
                    }
                }

            } catch (SQLException ex) {

                if (ex.getSQLState() != null &&
                    ex.getSQLState().startsWith("08")) {

                    JOptionPane.showMessageDialog(this,
                        "Database connection failed! Please try again.");

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Unable to update employee. Please try again.");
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
