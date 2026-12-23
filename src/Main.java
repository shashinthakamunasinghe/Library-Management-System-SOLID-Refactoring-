import java.util.ArrayList;
import java.util.List;

// INITIAL VERSION: intentionally combines many responsibilities.
interface LibraryOperations {
    void addBook(Book book);
    void removeBook(String bookId);
    void registerMember(Member member);
    void borrowBook(String memberId, String bookId);
    void returnBook(String loanId);
    double calculateFine(String memberType, int daysLate);
    void sendEmail(String to, String message);
    void sendSMS(String to, String message);
    void generateReport();
    void saveToDatabase();
}

class Book {
    String id, title, author;
    boolean isAvailable = true;

    Book(String id, String title, String author) {
        this.id = id; this.title = title; this.author = author;
    }
    void borrow() { isAvailable = false; }
    void returnBook() { isAvailable = true; }
    void saveToDatabase() { System.out.println("Book saved: " + id); }
    void printDetails() { System.out.println(title + " by " + author); }
}

class Member {
    String id, name, email, memberType;

    Member(String id, String name, String email, String memberType) {
        this.id = id; this.name = name; this.email = email; this.memberType = memberType;
    }
    void borrowBook(Book book) { book.borrow(); }
    void payFine(double amount) { System.out.println(name + " paid " + amount); }
    void sendEmail() { System.out.println("Email sent to " + email); }
    void saveToDatabase() { System.out.println("Member saved: " + id); }
}

class Loan {
    String id;
    Book book;
    Member member;
    int daysLate;

    Loan(String id, Book book, Member member) {
        this.id = id; this.book = book; this.member = member;
    }
    double calculateFine() {
        if (member.memberType.equalsIgnoreCase("student")) return daysLate * 10.0;
        return daysLate * 20.0;
    }
    void sendOverdueNotification() {
        System.out.println("Overdue notice sent to " + member.email);
    }
    void saveToDatabase() { System.out.println("Loan saved: " + id); }
}

class Notification {
    String id, message, type;
    Notification(String id, String message, String type) {
        this.id = id; this.message = message; this.type = type;
    }
    void sendEmail() { System.out.println("Email: " + message); }
    void sendSMS() { System.out.println("SMS: " + message); }
}

class MySQLDatabase {
    void connect() { System.out.println("Connected to MySQL (simulation)."); }
    void executeQuery(String query) { System.out.println("SQL: " + query); }
}

class EmailService {
    void sendEmail(String to, String message) {
        System.out.println("Email sent to " + to + ": " + message);
    }
}

class LibraryManager implements LibraryOperations {
    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();
    private MySQLDatabase database = new MySQLDatabase();
    private EmailService emailService = new EmailService();

    public void addBook(Book book) { books.add(book); book.saveToDatabase(); }
    public void removeBook(String bookId) {
        books.removeIf(book -> book.id.equals(bookId));
    }
    public void registerMember(Member member) {
        members.add(member); member.saveToDatabase();
    }
    public void borrowBook(String memberId, String bookId) {
        Member member = findMember(memberId);
        Book book = findBook(bookId);
        if (member == null || book == null || !book.isAvailable) {
            System.out.println("Cannot borrow this book."); return;
        }
        member.borrowBook(book);
        Loan loan = new Loan("L" + (loans.size() + 1), book, member);
        loans.add(loan);
        loan.saveToDatabase();
        emailService.sendEmail(member.email, "You borrowed " + book.title);
    }
    public void returnBook(String loanId) {
        for (Loan loan : loans) {
            if (loan.id.equals(loanId)) {
                loan.book.returnBook();
                System.out.println("Returned: " + loan.book.title);
                return;
            }
        }
        System.out.println("Loan not found.");
    }
    public double calculateFine(String memberType, int daysLate) {
        return memberType.equalsIgnoreCase("student") ? daysLate * 10.0 : daysLate * 20.0;
    }
    public void sendEmail(String to, String message) { emailService.sendEmail(to, message); }
    public void sendSMS(String to, String message) {
        System.out.println("SMS sent to " + to + ": " + message);
    }
    public void generateReport() {
        System.out.println("Books: " + books.size() + ", Members: " + members.size()
                + ", Loans: " + loans.size());
    }
    public void saveToDatabase() {
        database.connect();
        database.executeQuery("SAVE ALL LIBRARY DATA");
    }
    private Member findMember(String id) {
        for (Member m : members) if (m.id.equals(id)) return m;
        return null;
    }
    private Book findBook(String id) {
        for (Book b : books) if (b.id.equals(id)) return b;
        return null;
    }
}

public class Main {
    public static void main(String[] args) {
        LibraryManager library = new LibraryManager();
        Book book = new Book("B01", "Clean Code", "Robert C. Martin");
        Member member = new Member("M01", "Nimal", "nimal@example.com", "student");

        library.addBook(book);
        library.registerMember(member);
        library.borrowBook("M01", "B01");
        library.generateReport();
        System.out.println("Fine for 2 late days: " + library.calculateFine("student", 2));
        library.returnBook("L1");
        library.saveToDatabase();
    }
}
