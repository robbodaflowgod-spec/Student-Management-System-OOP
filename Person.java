 abstract class Person {
    protected String name;
    protected String idNumber;

    public Person(String name, String idNumber) {
        this.name = name;
        this.idNumber = idNumber;
    }

    // Abstract method to be implemented by subclasses
    public abstract void displayDetails();
}