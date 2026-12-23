
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LibraryManager implements LibraryOperations {

    private List<Book> books;
    private List<Member> members;
    private List<Loan> loans;

    private BookService bookService;
    private MemberService memberService;
    private LoanService loanService;
    private FineCalculator fineCalculator;
    private NotificationService notificationService;
    private ReportService reportService;
    private LibraryDataStore dataStore;

    // Constructor
    public LibraryManager() {

        books = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();

        bookService = new BookService(books);
        memberService = new MemberService(members);

        // OCP: Register different fine policies
        fineCalculator = new FineCalculator(
                Arrays.asList(
                        new StudentFinePolicy(),
                        new StaffFinePolicy()));

        notificationService = new NotificationService();

        loanService = new LoanService(
                loans,
                books,
                members,
                fineCalculator,
                notificationService);

        reportService = new ReportService(
                books,
                members,
                loans);

        dataStore = new LibraryDataStore();
    }

    // Add a book
    @Override
    public void addBook(Book book) {
        bookService.addBook(book);
    }

    // Remove a book
    @Override
    public void removeBook(String bookId) {
        bookService.removeBook(bookId);
    }

    // Register a member
    @Override
    public void registerMember(Member member) {
        memberService.registerMember(member);
    }

    // Borrow a book
    @Override
    public void borrowBook(String memberId, String bookId) {
        loanService.borrowBook(memberId, bookId);
    }

    // Return a book
    @Override
    public void returnBook(String loanId) {
        loanService.returnBook(loanId);
    }

    // Calculate fine
    @Override
    public double calculateFine(String memberType, int daysLate) {
        return fineCalculator.calculateFine(memberType, daysLate);
    }

    // Send email
    @Override
    public void sendEmail(String to, String message) {
        notificationService.sendEmail(to, message);
    }

    // Send SMS
    @Override
    public void sendSMS(String phone, String message) {
        notificationService.sendSMS(phone, message);
    }

    // Generate report
    @Override
    public void generateReport() {
        reportService.generateMonthlyReport();
    }

    // Save data to database
    @Override
    public void saveToDatabase() {
        dataStore.saveAll(books, members, loans);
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
}
