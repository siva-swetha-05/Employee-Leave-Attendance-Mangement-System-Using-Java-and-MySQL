
package gui;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    private final Color navy = new Color(25, 42, 86);
    private final Color background = new Color(245, 247, 250);
    private final Color buttonColor = Color.WHITE;

    public Dashboard() {

        setTitle("Employee Leave and Attendance Management System");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(navy);
        header.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        JLabel title = new JLabel(
            "EMPLOYEE MANAGEMENT SYSTEM"
        );

        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel(
            "Leave and Attendance Management"
        );

        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(220, 225, 240));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1, 5, 5));
        titlePanel.setBackground(navy);
        titlePanel.add(title);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);

        // Main panel
        JPanel panel = new JPanel(new GridLayout(5, 2, 20, 20));
        panel.setBackground(background);
        panel.setBorder(
            BorderFactory.createEmptyBorder(35, 50, 35, 50)
        );

        // Create buttons
        JButton addEmployee = new JButton("Add Employee");
        JButton viewEmployee = new JButton("View Employees");
        JButton updateEmployee = new JButton("Update Employee");
        JButton applyLeave = new JButton("Apply Leave");
        JButton viewLeave = new JButton("View Leave Details");
        JButton attendance = new JButton("Mark Attendance");
        JButton deleteEmployee = new JButton("Delete Employee");
        JButton updateLeave = new JButton("Approve / Reject Leave");
        JButton viewAttendance = new JButton("View Attendance");
        JButton logout = new JButton("Logout");

        // Button styling
        JButton[] buttons = {
            addEmployee, viewEmployee,
            updateEmployee, applyLeave,
            viewLeave, attendance,
            deleteEmployee, updateLeave,
            viewAttendance, logout
        };

        for (JButton button : buttons) {

            button.setFont(new Font("Segoe UI", Font.BOLD, 15));
            button.setBackground(buttonColor);
            button.setForeground(navy);
            button.setFocusPainted(false);

            button.setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                        new Color(210, 215, 225)
                    ),
                    BorderFactory.createEmptyBorder(15, 10, 15, 10)
                )
            );

            button.setCursor(new Cursor(Cursor.HAND_CURSOR));

            panel.add(button);
        }

        // Button actions
        addEmployee.addActionListener(e ->
            new AddEmployeeFrame()
        );

        viewEmployee.addActionListener(e ->
            new ViewEmployeeFrame()
        );

        updateEmployee.addActionListener(e ->
            new UpdateEmployeeFrame()
        );

        applyLeave.addActionListener(e ->
            new ApplyLeaveFrame()
        );

        viewLeave.addActionListener(e ->
            new ViewLeaveFrame()
        );

        attendance.addActionListener(e ->
            new AttendanceFrame()
        );

        deleteEmployee.addActionListener(e ->
            new DeleteEmployeeFrame()
        );

        updateLeave.addActionListener(e ->
            new UpdateLeaveStatusFrame()
        );

        viewAttendance.addActionListener(e ->
            new ViewAttendanceFrame()
        );

        // Logout
        logout.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout Confirmation",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                new LoginFrame();
                dispose();
            }
        });

        // Add panels
        add(header, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        getContentPane().setBackground(background);

        setVisible(true);
    }
}
