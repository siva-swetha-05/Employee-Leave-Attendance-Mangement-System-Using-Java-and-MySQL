
public class Employee {

    int employeeId;
    String employeeName;
    String department;
    String email;

    public Employee(int employeeId, String employeeName,
                    String department, String email) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.email = email;
    }

    public void displayDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Email: " + email);
    }
}
