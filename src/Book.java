
public class Book {

    private String id;
    private String title;
    private String author;
    private boolean isAvailable;

    // Constructor
    public Book(String id, String title, String author) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    // Borrow Book
    public void borrow() {

        if (isAvailable) {

            isAvailable = false;

            System.out.println(title + " borrowed successfully.");

        } else {

            System.out.println(title + " is not available.");
        }
    }

    // Return Book
    public void returnBook() {

        isAvailable = true;

        System.out.println(title + " returned successfully.");
    }

    // Save Book
    public void saveToDatabase() {

        System.out.println("Book saved: " + title);
    }

    // Print Book Details
    public void printDetails() {

        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + isAvailable);
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}
