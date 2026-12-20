
public class Attendance {

    int employeeId;
    String date;
    String checkIn;
    String checkOut;
    String status;

    public Attendance(int employeeId, String date,
                      String checkIn, String checkOut) {

        this.employeeId = employeeId;
        this.date = date;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.status = "Present";
    }

    public void displayAttendance() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Date: " + date);
        System.out.println("Check In: " + checkIn);
        System.out.println("Check Out: " + checkOut);
        System.out.println("Status: " + status);
    }
}
