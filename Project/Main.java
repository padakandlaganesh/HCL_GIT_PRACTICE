package Project;

public class Main {

    public static void main(String[] args) {

        // Creating Student object
        Student s1 = new Student(
            1, "Ganesh", 20, "CSE", 101
        );

        // Creating Librarian object
        Librarian l1 = new Librarian(
            2, "Ramesh", 35, 30000, "Senior Librarian"
        );

        // Creating Library object
        Library library = new Library();

        // Creating Book objects
        Book b1 = new Book(101, "Java", "James Gosling");
        Book b2 = new Book(102, "Python", "Guido van Rossum");
        Book b3 = new Book(103, "C Programming", "Dennis Ritchie");

        // Adding books to library
        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        System.out.println("\n----- STUDENT DETAILS -----");
        s1.displayDetails();

        System.out.println("\n----- LIBRARIAN DETAILS -----");
        l1.displayDetails();

        System.out.println("\n----- ALL BOOKS -----");
        library.displayBooks();

        System.out.println("\n----- ISSUE BOOK -----");
        library.issueBook(101);

        System.out.println("\n----- RETURN BOOK -----");
        library.returnBook(101);

        System.out.println("\n----- UPDATED BOOK DETAILS -----");
        library.displayBooks();
    }
}