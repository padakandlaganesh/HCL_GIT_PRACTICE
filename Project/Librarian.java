package Project;

public class Librarian extends Person {

    private double salary;
    private String designation;

    // Constructor
    public Librarian(int id, String name, int age,double salary, String designation) {

        super(id, name, age);

        this.salary = salary;
        this.designation = designation;
    }

    // Method overriding
    @Override
    public void displayDetails() {

        System.out.println("Librarian ID: " + getId());
        System.out.println("Librarian Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Salary: " + salary);
        System.out.println("Designation: " + designation);
    }
}
