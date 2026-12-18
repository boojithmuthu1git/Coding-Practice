public class StudentRegistration {
    static int totalStudents = 0;

    int studentId;
    String name;

    StudentRegistration(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId + ", Name: " + name);
    }

    static void displayTotalStudents() {
        System.out.println("Total registered students: " + totalStudents);
    }

    public static void main(String[] args) {
        StudentRegistration s1 = new StudentRegistration(101, "Arun");
        StudentRegistration s2 = new StudentRegistration(102, "Bala");
        StudentRegistration s3 = new StudentRegistration(103, "Divya");
        StudentRegistration s4 = new StudentRegistration(104, "Kavi");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        displayTotalStudents();
    }
}
