package library;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Library System ===");
        Reader reader = new Reader("Alice");
        Librarian librarian = new Librarian("Bob");
        Admin admin = new Admin("Carol");

        Book book1 = new Book("Java Basics", "Author A");
        Book book2 = new Book("Advanced Java", "Author B");
        librarian.addBook(book1);
        librarian.addBook(book2);

        reader.bookBook(book1);
        reader.viewBookingHistory();
        reader.cancelBooking(book1);

        Branch branch = new Branch("Central Library");
        admin.addBranch(branch);

        admin.viewAnalytics(Arrays.asList(new Booking(reader, book2)));

        System.out.println("\n=== Ticket Machine Simulation ===");
        TicketMachine machine = new TicketMachine();
        machine.selectTicket();
        machine.insertMoney(50);
        machine.dispenseTicket();
        machine.cancelTransaction(); // тест отмены
    }
}