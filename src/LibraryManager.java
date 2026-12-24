import java.util.ArrayList;
import java.util.List;

public class LibraryManager {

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

    public LibraryManager() {

        books = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();

        bookService = new BookService(books);

        memberService = new MemberService(members);

        fineCalculator = new FineCalculator(
                List.of(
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

    public void addBook(Book book) {
        bookService.addBook(book);
    }

    public void removeBook(String bookId) {
        bookService.removeBook(bookId);
    }

    public void registerMember(Member member) {
        memberService.registerMember(member);
    }

    public void borrowBook(String bookId, String memberId) {
        loanService.borrowBook(bookId, memberId);
    }

    public void returnBook(String loanId) {
        loanService.returnBook(loanId);
    }

    public double calculateFine(String memberType, int daysLate) {
        return fineCalculator.calculateFine(memberType, daysLate);
    }

    public void sendEmail(String to, String message) {
        notificationService.sendEmail(to, message);
    }

    public void sendSMS(String phoneNumber, String message) {
        notificationService.sendSMS(phoneNumber, message);
    }

    public void generateReport() {
        reportService.generateReport();
    }

    public void saveToDatabase() {
        dataStore.saveAll(books, members, loans);
    }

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