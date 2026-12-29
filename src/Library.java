import java.util.ArrayList;
import java.util.List;

public class Library {
    private final List<Book> books = new ArrayList<>();

    public void add(Book book) {
        books.add(book);
    }

    public Book findByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn() == isbn) return b;
        }
        return null;
    }

    public List<Book> search(String query) {
        List<Book> results = new ArrayList<>();
        for (Book b : books) {
            if (b.getTitle().contains(query)) results.add(b);
        }
        return results;
    }

    public void checkout(String isbn) {
        Book b = findByIsbn(isbn);
        b.setAvailable(false);
    }

    public void giveBack(String isbn) {
        Book b = findByIsbn(isbn);
        b.setAvailable(true);
    }

    public List<Book> all() {
        return books;
    }
}
