import java.util.List;

public class BookService {

    private List<Book> books;

    public BookService(List<Book> books) {

        this.books = books;
    }

    // Add Book
    public void addBook(Book book) {

        books.add(book);

        System.out.println("Book added: " + book.getTitle());
    }

    // Remove Book
    public void removeBook(String bookId) {

        boolean removed = books.removeIf(
                book -> book.getId().equals(bookId));

        if (removed) {

            System.out.println("Book removed successfully.");

        } else {

            System.out.println("Book not found.");
        }
    }

    public List<Book> getBooks() {
        return books;
    }
}