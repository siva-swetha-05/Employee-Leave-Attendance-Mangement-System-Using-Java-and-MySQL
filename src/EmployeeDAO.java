
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class EmployeeDAO {

    // Method 1: Add Employee
    public void addEmployee(Employee emp) {

        if (emp == null) {
            System.out.println("Employee details cannot be empty!");
            return;
        }

        String sql = "INSERT INTO Employee "
                   + "(employeeId, employeeName, department, email) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, emp.employeeId);
            ps.setString(2, emp.employeeName);
            ps.setString(3, emp.department);
            ps.setString(4, emp.email);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Employee saved successfully!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println(
                    "Employee ID already exists. Use a unique ID!"
                );

            } else if (e.getSQLState() != null
                    && e.getSQLState().startsWith("08")) {

                System.out.println(
                    "Database connection problem!"
                );

            } else {
                System.out.println(
                    "Unable to save employee. Please try again."
                );
            }

            System.err.println("Database error: " + e.getMessage());
        }
    }

    // Method 2: View Employees
    public void viewEmployees() {

        String sql = "SELECT * FROM Employee ORDER BY employeeId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== EMPLOYEE DETAILS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Employee ID: "
                    + rs.getInt("employeeId"));

                System.out.println("Employee Name: "
                    + rs.getString("employeeName"));

                System.out.println("Department: "
                    + rs.getString("department"));

                System.out.println("Email: "
                    + rs.getString("email"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No employee records found!");
            }

        } catch (SQLException e) {

            System.out.println(
                "Unable to retrieve employee details."
            );

            System.err.println("Database error: " + e.getMessage());
        }
    }
}
