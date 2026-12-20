
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class LeaveDAO {

    // Method 1: Apply for Leave
    public void applyLeave(Leave leave) {

        if (leave == null) {
            System.out.println("Leave details cannot be empty!");
            return;
        }

        String sql = "INSERT INTO LeaveDetails "
                   + "(leaveId, employeeId, leaveType, startDate, endDate, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, leave.leaveId);
            ps.setInt(2, leave.employeeId);
            ps.setString(3, leave.leaveType);
            ps.setString(4, leave.startDate);
            ps.setString(5, leave.endDate);
            ps.setString(6, leave.status);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Leave applied successfully!");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {

                System.out.println(
                    "Leave ID already exists. Enter a unique Leave ID!"
                );

            } else if (e.getErrorCode() == 1452) {

                System.out.println(
                    "Employee ID does not exist!"
                );

            } else if (e.getSQLState() != null
                    && e.getSQLState().startsWith("08")) {

                System.out.println(
                    "Database connection problem!"
                );

            } else {

                System.out.println(
                    "Unable to apply leave. Please try again."
                );
            }

            System.err.println("Database error: " + e.getMessage());
        }
    }

    // Method 2: View Leave Details
    public void viewLeaves() {

        String sql =
            "SELECT * FROM LeaveDetails ORDER BY leaveId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== LEAVE DETAILS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(
                    "Leave ID: " + rs.getInt("leaveId")
                );

                System.out.println(
                    "Employee ID: " + rs.getInt("employeeId")
                );

                System.out.println(
                    "Leave Type: " + rs.getString("leaveType")
                );

                System.out.println(
                    "Start Date: " + rs.getString("startDate")
                );

                System.out.println(
                    "End Date: " + rs.getString("endDate")
                );

                System.out.println(
                    "Status: " + rs.getString("status")
                );

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No leave records found!");
            }

        } catch (SQLException e) {

            System.out.println(
                "Unable to retrieve leave details."
            );

            System.err.println("Database error: " + e.getMessage());
        }
    }
}
