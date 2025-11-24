package library;

import java.util.*;

public class Reader {
    private String name;
    private List<Booking> bookings = new ArrayList<>();

    public Reader(String name) { this.name = name; }

    public String getName() { return name; }

    public void bookBook(Book book) {
        if (book.isAvailable()) {
            Booking booking = new Booking(this, book);
            bookings.add(booking);
            book.setAvailable(false);
            System.out.println(name + " booked " + book.getTitle());
        } else {
            System.out.println(book.getTitle() + " is not available");
        }
    }

    public void cancelBooking(Book book) {
        bookings.removeIf(b -> {
            if (b.getBook().equals(book)) {
                book.setAvailable(true);
                System.out.println(name + " canceled booking " + book.getTitle());
                return true;
            }
            return false;
        });
    }

    public void viewBookingHistory() {
        System.out.println(name + " booking history:");
        for (Booking b : bookings) {
            System.out.println("- " + b.getBook().getTitle());
        }
    }
}