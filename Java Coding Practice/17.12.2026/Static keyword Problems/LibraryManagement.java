public class LibraryManagement {
    static int totalBooks = 0;

    static {
        System.out.println("Library book management system is ready.");
    }

    String isbn;
    String title;
    String author;

    LibraryManagement(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn + ", Title: " + title + ", Author: " + author);
    }

    static void displayTotalBooks() {
        System.out.println("Total books in collection: " + totalBooks);
    }

    public static void main(String[] args) {
        LibraryManagement b1 =
                new LibraryManagement("978-01", "Java Basics", "James");
        LibraryManagement b2 =
                new LibraryManagement("978-02", "Data Structures", "Nina");
        LibraryManagement b3 =
                new LibraryManagement("978-03", "Clean Code", "Robert");

        b1.display();
        b2.display();
        b3.display();
        displayTotalBooks();
    }
}
