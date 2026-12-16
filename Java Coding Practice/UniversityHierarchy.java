class Institution implements AutoCloseable {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution constructed.");
    }

    @Override
    public void close() {
        System.out.println("Institution cleaned up.");
    }
}

class College extends Institution {
    String affiliatedUniversity;
    int numberOfDepartments;

    College(String name, String location, String affiliatedUniversity,
            int numberOfDepartments) {
        super(name, location);
        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;
        System.out.println("College constructed.");
    }

    @Override
    public void close() {
        System.out.println("College cleaned up.");
        super.close();
    }
}

class Department extends College {
    String departmentName;
    String hod;

    Department(String name, String location, String affiliatedUniversity,
               int numberOfDepartments, String departmentName, String hod) {
        super(name, location, affiliatedUniversity, numberOfDepartments);
        this.departmentName = departmentName;
        this.hod = hod;
        System.out.println("Department constructed.");
    }

    @Override
    public void close() {
        System.out.println("Department cleaned up.");
        super.close();
    }

    void display() {
        System.out.println(name + " | " + location + " | "
            + affiliatedUniversity + " | " + departmentName + " | " + hod);
    }
}

public class UniversityHierarchy {
    public static void main(String[] args) {
        // try-with-resources calls close() automatically at the end of the block.
        try (Department dept = new Department(
                "ABC Institution", "Coimbatore", "Anna University",
                8, "Computer Science", "Dr. Ravi")) {
            dept.display();
        }
    }
}

/*
Construction order: Institution -> College -> Department.
Cleanup order: Department -> College -> Institution.
Cleanup is reversed because the most specific object is cleaned first,
while its parent resources are still available. Java does not provide
C++-style deterministic destructors; AutoCloseable/close() is used here.
*/