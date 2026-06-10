// Q1: Library Management System - Book, PrintedBook, EBook with polymorphism

class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = true;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public void displayBorrowingRules() {
        System.out.println("General borrowing rules apply.");
    }

    public void displayInfo() {
        System.out.println("Title: " + title + " | Author: " + author
                + " | ISBN: " + isbn + " | Available: " + isAvailable);
    }
}

class PrintedBook extends Book {
    private int numberOfPages;
    private String publisher;

    public PrintedBook(String title, String author, String isbn, int numberOfPages, String publisher) {
        super(title, author, isbn);
        this.numberOfPages = numberOfPages;
        this.publisher = publisher;
    }

    @Override
    public void displayBorrowingRules() {
        System.out.println("Printed Book Rules: Max borrow period = 14 days | Fine: Rs.5/day after due date.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Pages: " + numberOfPages + " | Publisher: " + publisher);
    }
}

class EBook extends Book {
    private String format;    // PDF, EPUB, MOBI
    private double fileSizeMB;

    public EBook(String title, String author, String isbn, String format, double fileSizeMB) {
        super(title, author, isbn);
        this.format = format;
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public void displayBorrowingRules() {
        System.out.println("EBook Rules: Max borrow period = 7 days | Auto-expires | No physical return needed.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Format: " + format + " | Size: " + fileSizeMB + " MB");
    }
}

public class Q1_LibraryManagement {
    public static void main(String[] args) {
        Book[] books = {
            new PrintedBook("Clean Code", "Robert C. Martin", "978-0132350884", 431, "Prentice Hall"),
            new EBook("Effective Java", "Joshua Bloch", "978-0134686097", "PDF", 5.2)
        };

        System.out.println("===== LIBRARY CATALOG =====");
        for (Book book : books) {
            book.displayInfo();
            book.displayBorrowingRules(); // Runtime polymorphism
            System.out.println();
        }
    }
}
