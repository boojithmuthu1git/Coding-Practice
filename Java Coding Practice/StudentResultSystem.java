class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;
    String department;

    Student(String name, int age, int rollNumber, String department) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.department = department;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int rollNumber, String department,
                    double cgpa, String thesisTitle) {
        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String getResult() {
        if (cgpa >= 8.5) return "Distinction";
        if (cgpa >= 7.0) return "First Class";
        return "Pass";
    }

    @Override
    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());
    }
}

public class StudentResultSystem {
    public static void main(String[] args) {
        GraduateStudent s1 = new GraduateStudent(
            "Anu", 23, 501, "CSE", 9.1, "Machine Learning");
        GraduateStudent s2 = new GraduateStudent(
            "Bala", 24, 502, "IT", 7.6, "Cloud Computing");
        GraduateStudent s3 = new GraduateStudent(
            "Charan", 23, 503, "ECE", 6.5, "Embedded Systems");

        s1.display();
        System.out.println();
        s2.display();
        System.out.println();
        s3.display();
    }
}