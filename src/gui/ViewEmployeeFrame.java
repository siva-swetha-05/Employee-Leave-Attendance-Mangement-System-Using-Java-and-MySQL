
package gui;

import database.DBConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewEmployeeFrame extends JFrame {

    public ViewEmployeeFrame() {

        setTitle("View Employees");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color navy = new Color(25, 42, 86);
        Color background = new Color(245, 247, 250);

        JLabel title = new JLabel(
            "EMPLOYEE DETAILS",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(navy);
        title.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        String[] columns = {
            "Employee ID", "Employee Name", "Department", "Email"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);

        table.setRowHeight(35);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(210, 225, 250));
        table.setSelectionForeground(Color.BLACK);
        table.setGridColor(new Color(225, 225, 225));

        JTableHeader tableHeader = table.getTableHeader();

        tableHeader.setBackground(navy);
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );
        tableHeader.setPreferredSize(new Dimension(0, 40));

        DefaultTableCellRenderer centerRenderer =
            new DefaultTableCellRenderer();

        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel()
                .getColumn(i)
                .setCellRenderer(centerRenderer);
        }

        String sql =
            "SELECT * FROM Employee ORDER BY employeeId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("employeeId"),
                    rs.getString("employeeName"),
                    rs.getString("department"),
                    rs.getString("email")
                };

                model.addRow(row);
            }

            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this,
                    "No employee records found!");
            }

        } catch (SQLException ex) {

            if (ex.getSQLState() != null &&
                ex.getSQLState().startsWith("08")) {

                JOptionPane.showMessageDialog(this,
                    "Database connection failed! Please try again.");

            } else {

                JOptionPane.showMessageDialog(this,
                    "Unable to load employee details. Please try again.");
            }

            ex.printStackTrace();
        }

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JPanel bottomPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.setBackground(background);
        bottomPanel.setBorder(
            BorderFactory.createEmptyBorder(5, 20, 15, 25)
        );

        JButton backButton = new JButton("Back to Dashboard");

        backButton.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        backButton.setBackground(navy);
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        bottomPanel.add(backButton);

        backButton.addActionListener(e -> {
            new Dashboard();
            dispose();
        });

        getContentPane().setBackground(background);

        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
