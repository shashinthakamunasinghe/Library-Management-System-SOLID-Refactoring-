
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class LibraryManager implements LibraryOperations {

    private List<Book> books;
    private List<Member> members;
    private List<Loan> loans;

    private MySQLDatabase database;
    private EmailService emailService;

    public LibraryManager() {

        books = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();

        database = new MySQLDatabase();
        emailService = new EmailService();
    }

    // Add Book
    public void addBook(Book book) {

        books.add(book);

        System.out.println("Book added: " + book.getTitle());
    }

    // Remove Book
    @Override
    public void removeBook() {

        if (!books.isEmpty()) {

            Book book = books.remove(0);

            System.out.println("Book removed: " + book.getTitle());

        } else {

            System.out.println("No books available.");
        }
    }

    // Register Member
    public void registerMember(Member member) {

        members.add(member);

        System.out.println("Member registered: " + member.getName());
    }

    // Borrow Book
    public void borrowBook(String memberId, String bookId) {

        Member selectedMember = null;
        Book selectedBook = null;

        for (Member member : members) {

            if (member.getId().equals(memberId)) {
                selectedMember = member;
                break;
            }
        }

        for (Book book : books) {

            if (book.getId().equals(bookId)) {
                selectedBook = book;
                break;
            }
        }

        if (selectedMember == null || selectedBook == null) {

            System.out.println("Member or Book not found.");
            return;
        }

        if (!selectedBook.isAvailable()) {

            System.out.println("Book is not available.");
            return;
        }

        selectedMember.borrowBook(selectedBook);

        Loan loan = new Loan(
            "L" + (loans.size() + 1),
            selectedBook,
            selectedMember
        );

        loans.add(loan);

        emailService.sendEmail(
            selectedMember.getEmail(),
            "You borrowed: " + selectedBook.getTitle()
        );
    }

    // Return Book
    public void returnBook(String loanId) {

        for (Loan loan : loans) {

            if (loan.getId().equals(loanId)) {

                loan.getBook().returnBook();

                loan.setReturnDate(LocalDate.now());

                double fine = loan.calculateFine();

                if (fine > 0) {
                    System.out.println("Fine: Rs. " + fine);
                }

                System.out.println("Loan returned: " + loanId);

                return;
            }
        }

        System.out.println("Loan not found.");
    }

    // Calculate Fine
    public double calculateFine(String memberType, int daysLate) {

        double finePerDay;

        if (memberType.equalsIgnoreCase("Student")) {
            finePerDay = 10.0;
        }
        else if (memberType.equalsIgnoreCase("Staff")) {
            finePerDay = 5.0;
        }
        else {
            finePerDay = 20.0;
        }

        return Math.max(0, daysLate) * finePerDay;
    }

    // Send Notification
    public void sendNotification(Member member, String message) {

        emailService.sendEmail(member.getEmail(), message);
    }

    // Save All Data
    public void saveAllToDatabase() {

        database.connect();

        database.executeQuery("SAVE ALL BOOKS");
        database.executeQuery("SAVE ALL MEMBERS");
        database.executeQuery("SAVE ALL LOANS");

        System.out.println("All library data saved.");
    }

    // Generate Monthly Report
    public void generateMonthlyReport() {

        System.out.println("\n===== Monthly Library Report =====");

        System.out.println("Total Books: " + books.size());
        System.out.println("Total Members: " + members.size());
        System.out.println("Total Loans: " + loans.size());
    }

    // Getters
    public List<Book> getBooks() {
        return books;
    }

    public List<Member> getMembers() {
        return members;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    // Interface Implementations

    @Override
    public void addBook() {
        System.out.println("Add Book operation.");
    }

    @Override
    public void registerMember() {
        System.out.println("Register Member operation.");
    }

    @Override
    public void borrowBook() {
        System.out.println("Borrow Book operation.");
    }

    @Override
    public void returnBook() {
        System.out.println("Return Book operation.");
    }

    @Override
    public void calculateFine() {
        System.out.println("Fine Calculation operation.");
    }

    @Override
    public void sendEmail() {
        System.out.println("Email operation.");
    }

    @Override
    public void sendSMS() {
        System.out.println("SMS operation.");
    }

    @Override
    public void generateReport() {
        generateMonthlyReport();
    }

    @Override
    public void saveToDatabase() {
        saveAllToDatabase();
    }
}
