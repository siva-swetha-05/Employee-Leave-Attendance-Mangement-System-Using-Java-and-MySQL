
public class Leave {

    int leaveId;
    int employeeId;
    String leaveType;
    String startDate;
    String endDate;
    String status = "Pending";

    public Leave(int leaveId, int employeeId,
                 String leaveType, String startDate,
                 String endDate) {

        this.leaveId = leaveId;
        this.employeeId = employeeId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = "Pending";
    }

    public void displayLeaveDetails() {

        System.out.println("Leave ID: " + leaveId);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Leave Type: " + leaveType);
        System.out.println("Start Date: " + startDate);
        System.out.println("End Date: " + endDate);
        System.out.println("Status: " + status);
    }
}
