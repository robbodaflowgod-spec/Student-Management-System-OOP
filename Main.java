public class Main {
    public static void main(String[] args) {
        // Creating student objects
        Student s1 = new Student("Alice Wambui", "STU001", "Software Design", 85.5);
        Student s2 = new Student("John Doe", "STU002", "Data Structures", 58.0);

        // Demonstrating functionality
        System.out.println("UNIVERSITY STUDENT RECORDS\n");
        s1.displayDetails();
        s2.displayDetails();
    }
}