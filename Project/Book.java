package Project;

public class Book {

    // Encapsulation: Private variables
    private int bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    // Constructor
    public Book(int bookId, String title, String author) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;

        // Initially, the book is available
        this.isAvailable = true;
    }

    // Getter methods
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean getAvailability() {
        return isAvailable;
    }

    // Issue book
    public void issueBook() {

        if (isAvailable) {
            isAvailable = false;
            System.out.println(title + " has been issued.");
        }
        else {
            System.out.println(title + " is already issued.");
        }
    }

    // Return book
    public void returnBook() {

        if (!isAvailable) {
            isAvailable = true;
            System.out.println(title + " has been returned.");
        }
        else {
            System.out.println(title + " is already available.");
        }
    }

    // Display book details
    public void displayBookDetails() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + isAvailable);
    }
}