package library;

import java.util.*;

public class Librarian extends Reader {
    private List<Book> catalog = new ArrayList<>();

    public Librarian(String name) { super(name); }

    public void addBook(Book book) {
        catalog.add(book);
        System.out.println("Added book: " + book.getTitle());
    }

    public void removeBook(Book book) {
        catalog.remove(book);
        System.out.println("Removed book: " + book.getTitle());
    }

    public void listActiveBookings(List<Booking> allBookings) {
        System.out.println("Active bookings:");
        for (Booking b : allBookings) {
            System.out.println("- " + b.getBook().getTitle() + " by " + b.getReader().getName());
        }
    }

    public List<Book> getCatalog() { return catalog; }
}
