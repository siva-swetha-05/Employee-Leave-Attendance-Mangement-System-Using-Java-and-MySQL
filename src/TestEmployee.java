public class TestEmployee {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        Employee employee = new Employee(
            102,
            "Swetha",
            "IT",
            "swetha@gmail.com"
        );

        dao.addEmployee(employee);

        dao.viewEmployees();
    }
}