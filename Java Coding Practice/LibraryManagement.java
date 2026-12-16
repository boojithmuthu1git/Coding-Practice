import java.util.ArrayList;
import java.util.List;

abstract class LibraryItem {
    int id;
    String title;
    int year;
    static int totalItemsCreated = 0;

    LibraryItem() {
        this(0, "Untitled", 0);
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        totalItemsCreated++;
    }

    LibraryItem(LibraryItem other) {
        this(other.id, other.title, other.year);
    }

    abstract double lateFee(int days);
    abstract void display();
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
        this.author = "Unknown";
        this.pages = 0;
    }

    Book(int id, String title, int year, String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book other) {
        super(other);
        this.author = other.author;
        this.pages = other.pages;
    }

    @Override
    double lateFee(int days) {
        return Math.max(0, days) * 2.0;
    }

    @Override
    void display() {
        System.out.println("Book | " + id + " | " + title + " | " + year
            + " | Author: " + author + " | Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook() {
        super();
    }

    ReferenceBook(int id, String title, int year, String author, int pages,
                  int edition, boolean isRestricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    ReferenceBook(ReferenceBook other) {
        super(other);
        this.edition = other.edition;
        this.isRestricted = other.isRestricted;
    }

    @Override
    double lateFee(int days) {
        if (isRestricted) {
            return 0.0; // Cannot be borrowed, so no borrowing late fee applies.
        }
        return super.lateFee(days);
    }

    @Override
    void display() {
        super.display();
        System.out.println("   Reference edition: " + edition
            + " | Restricted: " + isRestricted);
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine() {
        super();
    }

    Magazine(int id, String title, int year, int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(Magazine other) {
        super(other);
        this.issueNumber = other.issueNumber;
        this.publisher = other.publisher;
    }

    @Override
    double lateFee(int days) {
        return Math.max(0, days) * 1.0;
    }

    @Override
    void display() {
        System.out.println("Magazine | " + id + " | " + title + " | " + year
            + " | Issue: " + issueNumber + " | Publisher: " + publisher);
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Book book = new Book(1, "Java Basics", 2024, "James", 350);
        ReferenceBook reference = new ReferenceBook(
            2, "Computer Encyclopedia", 2023, "Miller", 900, 3, true);
        Magazine magazine = new Magazine(3, "Tech Today", 2025, 18, "Tech Media");

        // Quick placeholder and duplicate examples.
        Book placeholder = new Book();
        Magazine magazineCopy = new Magazine(magazine);

        List<LibraryItem> items = new ArrayList<>();
        items.add(book);
        items.add(reference);
        items.add(magazine);
        items.add(placeholder);
        items.add(magazineCopy);

        for (LibraryItem item : items) {
            item.display();
            System.out.println("Late fee for 5 days: Rs. " + item.lateFee(5));
            System.out.println();
        }

        System.out.println("Total library items created: "
            + LibraryItem.totalItemsCreated);
    }
}