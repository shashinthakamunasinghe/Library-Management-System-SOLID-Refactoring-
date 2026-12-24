import java.util.ArrayList;
import java.util.List;

public class Main {

        public static void main(String[] args) {

                // Shared Data Collections
                List<Book> books = new ArrayList<>();
                List<Member> members = new ArrayList<>();
                List<Loan> loans = new ArrayList<>();

                // Create Concrete Implementations
                BookOperations bookService = new BookService(books);

                MemberOperations memberService = new MemberService(members);

                FineOperations fineCalculator = new FineCalculator(
                                List.of(
                                                new StudentFinePolicy(),
                                                new StaffFinePolicy()));

                EmailOperations emailService = new EmailService();

                NotificationOperations notificationService = new NotificationService(emailService);

                LoanOperations loanService = new LoanService(
                                loans,
                                books,
                                members,
                                fineCalculator,
                                notificationService);

                ReportOperations reportService = new ReportService(books, members, loans);

                DatabaseOperations database = new MySQLDatabase();

                DataOperations dataStore = new LibraryDataStore(database);

                // Inject Dependencies into LibraryManager
                LibraryManager library = new LibraryManager(
                                books,
                                members,
                                loans,
                                bookService,
                                memberService,
                                loanService,
                                fineCalculator,
                                notificationService,
                                reportService,
                                dataStore);

                // Add Books
                System.out.println("===== Add Books =====");

                Book book1 = new Book(
                                "B001",
                                "The World",
                                "Robert C. Martin");

                Book book2 = new Book(
                                "B002",
                                "Coding is Fun",
                                "James Gosling");

                library.addBook(book1);
                library.addBook(book2);

                // Register Members
                System.out.println("\n===== Register Members =====");

                Member student = new StudentMember(
                                "M001",
                                "Nimal",
                                "nimal@gmail.com");

                Member staff = new StaffMember(
                                "M002",
                                "Kamal",
                                "kamal@gmail.com");

                library.registerMember(student);
                library.registerMember(staff);

                // Borrow Book
                System.out.println("\n===== Borrow Book =====");

                library.borrowBook("B001", "M001");

                // Calculate Fine
                System.out.println("\n===== Calculate Fine =====");

                double studentFine = library.calculateFine("Student", 3);

                double staffFine = library.calculateFine("Staff", 3);

                System.out.println("Student Fine: Rs. " + studentFine);
                System.out.println("Staff Fine: Rs. " + staffFine);

                // Return Book
                System.out.println("\n===== Return Book =====");

                if (!library.getLoans().isEmpty()) {

                        String loanId = library.getLoans().get(0).getId();

                        library.returnBook(loanId);
                }

                // Book Details
                System.out.println("\n===== Book Details =====");

                for (Book book : library.getBooks()) {
                        book.printDetails();
                        System.out.println();
                }

                library.generateReport();

                // Database Operations
                System.out.println("\n===== Database Operations =====");

                library.saveToDatabase();

                // Notifications
                System.out.println("\n===== Notification =====");

                library.sendEmail(
                                "nimal@gmail.com",
                                "Your book is due soon.");

                library.sendSMS(
                                "0771234567",
                                "Your book is due soon.");

                // LSP Demonstration
                System.out.println("\n===== LSP Demonstration =====");

                student.payFine(30.0);
                staff.payFine(15.0);

                System.out.println("\n===== Program Completed =====");
        }
}