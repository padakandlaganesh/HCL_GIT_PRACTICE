package Project;


// Student inherits Person
public class Student extends Person {

    // Student-specific variables
    private String department;
    private int rollNumber;

    // Constructor
    public Student(int id, String name, int age,String department, int rollNumber)
    {
        // Calling parent constructor
        super(id, name, age);

        this.department = department;
        this.rollNumber = rollNumber;
    }

    // Method overriding
    @Override
    public void displayDetails() {

        System.out.println("Student ID: " + getId());
        System.out.println("Student Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Department: " + department);
        System.out.println("Roll Number: " + rollNumber);
    }
}
