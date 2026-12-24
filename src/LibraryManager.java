import java.util.List;

public class LibraryManager {

    private List<Book> books;
    private List<Member> members;
    private List<Loan> loans;

    private BookOperations bookService;
    private MemberOperations memberService;
    private LoanOperations loanService;
    private FineOperations fineCalculator;
    private NotificationOperations notificationService;
    private ReportOperations reportService;
    private DataOperations dataStore;

    public LibraryManager(
            List<Book> books,
            List<Member> members,
            List<Loan> loans,
            BookOperations bookService,
            MemberOperations memberService,
            LoanOperations loanService,
            FineOperations fineCalculator,
            NotificationOperations notificationService,
            ReportOperations reportService,
            DataOperations dataStore) {

        this.books = books;
        this.members = members;
        this.loans = loans;

        this.bookService = bookService;
        this.memberService = memberService;
        this.loanService = loanService;
        this.fineCalculator = fineCalculator;
        this.notificationService = notificationService;
        this.reportService = reportService;
        this.dataStore = dataStore;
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

    public void sendSMS(String phone, String message) {
        notificationService.sendSMS(phone, message);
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