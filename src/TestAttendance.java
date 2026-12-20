
public class TestAttendance {

    public static void main(String[] args) {

        AttendanceDAO dao = new AttendanceDAO();

        Attendance attendance = new Attendance(
            101,
            "2026-12-10",
            "09:00 AM",
            "05:00 PM"
        );

        dao.markAttendance(attendance);

        dao.viewAttendance();
    }
}
