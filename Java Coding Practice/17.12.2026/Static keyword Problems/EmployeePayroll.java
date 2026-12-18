public class EmployeePayroll {
    static int nextEmployeeId = 1001;
    static int totalEmployees = 0;

    int employeeId;
    String name;
    double salary;

    EmployeePayroll(String name, double salary) {
        this.employeeId = nextEmployeeId++;
        this.name = name;
        this.salary = salary;
        totalEmployees++;
    }

    void display() {
        System.out.printf("ID: %d, Name: %s, Salary: %.2f%n",
                employeeId, name, salary);
    }

    static void displayTotalEmployees() {
        System.out.println("Total employees: " + totalEmployees);
    }

    public static void main(String[] args) {
        EmployeePayroll[] employees = {
            new EmployeePayroll("Anu", 30000),
            new EmployeePayroll("Bharath", 35000),
            new EmployeePayroll("Charan", 32000),
            new EmployeePayroll("Divya", 40000),
            new EmployeePayroll("Ezhil", 38000)
        };

        for (EmployeePayroll employee : employees) {
            employee.display();
        }
        displayTotalEmployees();
    }
}
