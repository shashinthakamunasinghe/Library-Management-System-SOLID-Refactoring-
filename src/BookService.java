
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

        for (Book book : books) {

            if (book.getId().equals(bookId)) {

                books.remove(book);

                System.out.println(
                        "Book removed: " + book.getTitle());

                return;
            }
        }

        System.out.println("Book not found.");
    }

    public List<Book> getBooks() {
        return books;
    }
}
