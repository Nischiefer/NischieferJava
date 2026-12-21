package abstractionPractice;
//### **Question 4: Library Management System (Aggregation)**
//
//Create a Java program using aggregation to manage library information.
//
//- Create a class `Book` with attributes `bookId`, `title`, and `author`.
//- Create a class `Library` with attributes `libraryName` and `location`.
//- Use aggregation to establish a relationship between `Library` and `Book`.
//- Create multiple book objects independently.
//- Add book objects to the library and display all book details.
//- Demonstrate that books can exist even after the library object is no longer referenced.
import java.util.ArrayList;
import java.util.List;

class Book {
    private int bookId;
    private String title;
    private String author;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    public void displayBook() {
        System.out.println("Book ID: " + bookId + " | Title: \"" + title + "\" | Author: " + author);
    }
}

class Library {
    private String libraryName;
    private String location;
    private List<Book> books; // Aggregation: Library HAS-A collection of independent Books

    public Library(String libraryName, String location) {
        this.libraryName = libraryName;
        this.location = location;
        this.books = new ArrayList<>();
    }

    // Add an existing Book object to the library
    public void addBook(Book book) {
        books.add(book);
    }

    public void displayLibraryBooks() {
        System.out.println("Library: " + libraryName + " (" + location + ")");
        System.out.println("Books Available:");
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            for (Book book : books) {
                book.displayBook();
            }
        }
        System.out.println("------------------------------------------------------------");
    }
}

public class Q4LibraryManagement {
    public static void main(String[] args) {
        // 1. Create multiple Book objects independently
        Book book1 = new Book(201, "Palpasa Cafe", "Narayan Wagle");
        Book book2 = new Book(202, "Seto Dharti", "Amar Neupane");
        Book book3 = new Book(203, "Clean Code", "Robert C. Martin");

        // 2. Create a Library and add the independent Book objects to it
        Library cityLibrary = new Library("Kathmandu Valley Public Library", "Exhibition Road");
        cityLibrary.addBook(book1);
        cityLibrary.addBook(book2);
        cityLibrary.addBook(book3);

        // 3. Display library and all its book details
        cityLibrary.displayLibraryBooks();

        // 4. Remove the reference to the Library object
        cityLibrary = null;

        // 5. Demonstrate that the Book objects still exist independently
        System.out.println("After Library object is dereferenced, books still exist:");
        book1.displayBook();
        book2.displayBook();
        book3.displayBook();
    }
}
