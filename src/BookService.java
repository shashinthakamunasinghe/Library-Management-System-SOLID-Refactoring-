import java.util.List;

public class BookService implements BookOperations {

    private List<Book> books;

    public BookService(List<Book> books) {
        this.books = books;
    }

    @Override
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    @Override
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