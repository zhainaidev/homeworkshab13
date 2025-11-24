package library;

public class Booking {
    private Reader reader;
    private Book book;

    public Booking(Reader reader, Book book) {
        this.reader = reader;
        this.book = book;
    }

    public Reader getReader() { return reader; }
    public Book getBook() { return book; }
}