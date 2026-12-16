import java.util.ArrayList;
import java.util.List;

abstract class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    abstract double calculatePay();

    void printPayroll() {
        System.out.println(id + " | " + name + " | Base salary: " + salary
            + " | Total pay: " + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary, String specialization,
           double consultationFee, int patientsSeen) {
        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    @Override
    double calculatePay() {
        return salary + consultationFee * patientsSeen;
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary, String shift, int wardNumber) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    @Override
    double calculatePay() {
        return salary + (shift.equalsIgnoreCase("night") ? 2000 : 0);
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary, String labName,
               int certifications) {
        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }

    @Override
    double calculatePay() {
        return salary + certifications * 500;
    }
}

public class HospitalStaffManagement {
    public static void main(String[] args) {
        List<Staff> staffList = new ArrayList<>();
        staffList.add(new Doctor(1, "Dr. Arun", 60000, "Cardiology", 300, 20));
        staffList.add(new Nurse(2, "Meena", 30000, "Night", 4));
        staffList.add(new Technician(3, "Kiran", 28000, "Pathology", 3));

        System.out.println("ID | Name | Base Salary | Total Pay");
        for (Staff staff : staffList) {
            staff.printPayroll(); // Runtime polymorphism selects each pay rule.
        }
    }
}