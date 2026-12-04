package Project;

import java.util.ArrayList;

public class Library {

    // Encapsulation
    private ArrayList<Book> books;

    // Constructor
    public Library() {
        books = new ArrayList<>();
    }

    // Add book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Display all books
    public void displayBooks() {

        for (Book book : books) {
            book.displayBookDetails();
            System.out.println("------------------");
        }
    }

    // Search book by ID
    public Book searchBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    // Issue book
    public void issueBook(int bookId) {

        Book book = searchBook(bookId);

        if (book != null) {
            book.issueBook();
        }
        else {
            System.out.println("Book not found!");
        }
    }

    // Return book
    public void returnBook(int bookId) {

        Book book = searchBook(bookId);

        if (book != null) {
            book.returnBook();
        }
        else {
            System.out.println("Book not found!");
        }
    }
}
