class Student extends Person {
    // Encapsulation: Private attributes
    private String course;
    private double marks;

    public Student(String name, String idNumber, String course, double marks) {
        super(name, idNumber);
        this.course = course;
        this.marks = marks;
    }

    // Getters and Setters (Encapsulation)
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    // Logic to calculate Grade
    public String calculateGrade() {
        if (marks >= 70) return "A";
        else if (marks >= 60) return "B";
        else if (marks >= 50) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }

    // Polymorphism: Overriding the abstract method
    @Override
    public void displayDetails() {
        System.out.println("================================");
        System.out.println("Student ID: " + idNumber);
        System.out.println("Name      : " + name);
        System.out.println("Course    : " + course);
        System.out.println("Marks     : " + marks);
        System.out.println("Grade     : " + calculateGrade());
        System.out.println("================================");
    }
}