
package gui;

import database.DBConnection;
import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeleteEmployeeFrame extends JFrame {

    public DeleteEmployeeFrame() {

        setTitle("Delete Employee");
        setSize(550, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color navy = new Color(25, 42, 86);
        Color background = new Color(245, 247, 250);
        Color red = new Color(200, 55, 55);

        JLabel title = new JLabel(
            "DELETE EMPLOYEE",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(navy);
        title.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        JPanel panel = new JPanel(new GridLayout(3, 2, 15, 20));

        panel.setBackground(background);
        panel.setBorder(
            BorderFactory.createEmptyBorder(35, 40, 35, 40)
        );

        JLabel idLabel = new JLabel("Employee ID:");

        idLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        JTextField idField = new JTextField();

        idField.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        JButton deleteButton = new JButton("Delete Employee");
        JButton backButton = new JButton("Back to Dashboard");

        deleteButton.setBackground(red);
        deleteButton.setForeground(Color.WHITE);

        backButton.setBackground(navy);
        backButton.setForeground(Color.WHITE);

        JButton[] buttons = {deleteButton, backButton};

        for (JButton button : buttons) {
            button.setFont(new Font("Segoe UI", Font.BOLD, 13));
            button.setFocusPainted(false);
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        panel.add(idLabel);
        panel.add(idField);
        panel.add(new JLabel(""));
        panel.add(deleteButton);
        panel.add(new JLabel(""));
        panel.add(backButton);

        deleteButton.addActionListener(e -> {

            String idText = idField.getText().trim();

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
                    "Please enter a valid Employee ID!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete Employee ID "
                + employeeId + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            String sql =
                "DELETE FROM Employee WHERE employeeId = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, employeeId);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(this,
                        "Employee Deleted Successfully!");

                    idField.setText("");

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Employee ID Not Found!");
                }

            } catch (SQLException ex) {

                if (ex.getErrorCode() == 1451) {

                    JOptionPane.showMessageDialog(this,
                        "Cannot delete this employee because related "
                        + "leave or attendance records exist.");

                } else if (ex.getSQLState() != null &&
                           ex.getSQLState().startsWith("08")) {

                    JOptionPane.showMessageDialog(this,
                        "Database connection failed! Please try again.");

                } else {

                    JOptionPane.showMessageDialog(this,
                        "Unable to delete employee. Please try again.");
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
