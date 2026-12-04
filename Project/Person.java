package Project;

public abstract class Person
{
    // Encapsulation: Private variables
    private int id;
    private String name;
    private int age;

    // Constructor
    public Person(int id, String name, int age) {

        this.id = id;
        this.name = name;
        this.age = age;
    }

    // Getter methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Abstract method
    // Child classes must provide their own implementation
    public abstract void displayDetails();

}