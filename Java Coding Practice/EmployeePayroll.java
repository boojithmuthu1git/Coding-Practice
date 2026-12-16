class Employee {
    int id;
    String name;
    double basicSalary;

    // Placeholder constructor: details can be filled later.
    Employee() {
        this(0, "Not Assigned", 0.0);
    }

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    Manager() {
        super();
    }

    Manager(int id, String name, double basicSalary,
            double bonusPercentage, int teamSize) {
        super(id, name, basicSalary);
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    double totalSalary() {
        return basicSalary + (basicSalary * bonusPercentage / 100);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + totalSalary());
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {
        Manager fullDetails = new Manager(101, "Arun", 50000, 20, 8);
        Manager pendingDetails = new Manager();

        // HR fills in the placeholder details later.
        pendingDetails.id = 102;
        pendingDetails.name = "Bala";
        pendingDetails.basicSalary = 40000;
        pendingDetails.bonusPercentage = 10;
        pendingDetails.teamSize = 5;

        System.out.println("FULL DETAILS");
        fullDetails.display();
        System.out.println("\\nDETAILS FILLED LATER");
        pendingDetails.display();
    }
}