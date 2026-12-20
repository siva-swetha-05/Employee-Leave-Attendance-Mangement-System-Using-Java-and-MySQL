
package gui;

import database.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddEmployeeFrame extends JFrame {

    public AddEmployeeFrame() {

        setTitle("Add Employee");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color navy = new Color(25, 42, 86);
        Color background = new Color(245, 247, 250);

        JLabel title = new JLabel(
            "ADD NEW EMPLOYEE",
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

        JButton saveButton = new JButton("Save Employee");
        JButton backButton = new JButton("Back to Dashboard");

        JLabel idLabel = new JLabel("Employee ID:");
        JLabel nameLabel = new JLabel("Employee Name:");
        JLabel deptLabel = new JLabel("Department:");
        JLabel emailLabel = new JLabel("Email:");

        JLabel[] labels = {
            idLabel, nameLabel, deptLabel, emailLabel
        };

        for (JLabel label : labels) {
            label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        }

        JButton[] buttons = {saveButton, backButton};

        for (JButton button : buttons) {
            button.setFont(new Font("Segoe UI", Font.BOLD, 13));
            button.setBackground(navy);
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        panel.add(idLabel);
        panel.add(idField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(deptLabel);
        panel.add(deptField);
        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(saveButton);
        panel.add(backButton);

        saveButton.addActionListener(e -> {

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
                    "Employee ID must contain numbers only!");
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

            String sql =
                "INSERT INTO Employee "
                + "(employeeId, employeeName, department, email) "
                + "VALUES (?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, employeeId);
                ps.setString(2, name);
                ps.setString(3, department);
                ps.setString(4, email);

                int result = ps.executeUpdate();

                if (result > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Employee Added Successfully!");

                    new Dashboard();
                    dispose();
                }

            } catch (SQLException ex) {

                if (ex.getErrorCode() == 1062) {

                    JOptionPane.showMessageDialog(this,
                        "This Employee ID already exists!");

                } else if (ex.getSQLState() != null &&
                           ex.getSQLState().startsWith("08")) {

                    JOptionPane.showMessageDialog(this,
                        "Database connection failed! Please try again.");

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Unable to add employee. Please check the details.");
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
