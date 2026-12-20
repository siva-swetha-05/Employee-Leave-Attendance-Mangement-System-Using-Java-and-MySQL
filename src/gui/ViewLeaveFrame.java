
package gui;

import database.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewLeaveFrame extends JFrame {

    private final Color navy = new Color(25, 45, 85);
    private final Color background = new Color(245, 247, 250);

    public ViewLeaveFrame() {

        setTitle("View Leave Details");
        setSize(950, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JLabel heading = new JLabel("EMPLOYEE LEAVE DETAILS");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBorder(BorderFactory.createEmptyBorder(25, 10, 25, 10));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(navy);
        headerPanel.add(heading, BorderLayout.CENTER);

        // Table columns
        String[] columns = {
            "Leave ID",
            "Employee ID",
            "Leave Type",
            "Start Date",
            "End Date",
            "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);

        // Table styling
        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setForeground(new Color(45, 45, 45));
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(210, 220, 240));
        table.setSelectionForeground(Color.BLACK);
        table.setGridColor(new Color(225, 230, 235));

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tableHeader.setBackground(navy);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setPreferredSize(new Dimension(0, 40));
        tableHeader.setReorderingAllowed(false);

        // Load leave records
        String sql = "SELECT * FROM LeaveDetails ORDER BY leaveId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("leaveId"),
                    rs.getInt("employeeId"),
                    rs.getString("leaveType"),
                    rs.getString("startDate"),
                    rs.getString("endDate"),
                    rs.getString("status")
                };

                model.addRow(row);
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
                    "Unable to load leave details. Please try again.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }

            ex.printStackTrace();
        }

        // Display table or empty message
        if (model.getRowCount() == 0) {

            JLabel emptyLabel = new JLabel("No leave records found.");
            emptyLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            emptyLabel.setForeground(Color.GRAY);
            emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);

            add(emptyLabel, BorderLayout.CENTER);

        } else {

            add(new JScrollPane(table), BorderLayout.CENTER);
        }

        // Back button
        JButton backButton = new JButton("Back to Dashboard");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        backButton.setBackground(navy);
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorder(
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        );
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(background);
        bottomPanel.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );
        bottomPanel.add(backButton);

        backButton.addActionListener(e -> {
            new Dashboard();
            dispose();
        });

        add(headerPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.SOUTH);

        getContentPane().setBackground(background);
        setVisible(true);
    }
}
