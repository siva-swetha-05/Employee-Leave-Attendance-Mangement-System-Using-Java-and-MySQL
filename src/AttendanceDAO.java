
import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class AttendanceDAO {

    // Method 1: Mark Attendance
    public void markAttendance(Attendance attendance) {

        String sql = "INSERT INTO Attendance "
                   + "(employeeId, attendanceDate, checkIn, checkOut, status) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, attendance.employeeId);
            ps.setString(2, attendance.date);
            ps.setString(3, attendance.checkIn);
            ps.setString(4, attendance.checkOut);
            ps.setString(5, attendance.status);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Attendance marked successfully!");
            }

        } catch (SQLException e) {

            if ("08".equals(e.getSQLState().substring(0, 2))) {
                System.out.println("Database connection error!");
            } else if (e.getErrorCode() == 1452) {
                System.out.println("Employee ID does not exist!");
            } else {
                System.out.println("Error marking attendance!");
            }

            e.printStackTrace();
        }
    }

    // Method 2: View Attendance
    public void viewAttendance() {

        String sql = "SELECT * FROM Attendance ORDER BY attendanceId";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== ATTENDANCE DETAILS =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Attendance ID: "
                    + rs.getInt("attendanceId"));

                System.out.println("Employee ID: "
                    + rs.getInt("employeeId"));

                System.out.println("Date: "
                    + rs.getString("attendanceDate"));

                System.out.println("Check In: "
                    + rs.getString("checkIn"));

                System.out.println("Check Out: "
                    + rs.getString("checkOut"));

                System.out.println("Status: "
                    + rs.getString("status"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("No attendance records found!");
            }

        } catch (SQLException e) {
            System.out.println("Error viewing attendance!");
            e.printStackTrace();
        }
    }
}
