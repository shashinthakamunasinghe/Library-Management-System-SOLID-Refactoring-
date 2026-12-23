import java.util.List;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LoanService {

    private List<Loan> loans;
    private List<Book> books;
    private List<Member> members;

    private FineCalculator fineCalculator;
    private NotificationService notificationService;

    public LoanService(
            List<Loan> loans,
            List<Book> books,
            List<Member> members,
            FineCalculator fineCalculator,
            NotificationService notificationService) {

        this.loans = loans;
        this.books = books;
        this.members = members;

        this.fineCalculator = fineCalculator;
        this.notificationService = notificationService;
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

        selectedBook.borrow();

        Loan loan = new Loan(
                "L" + (loans.size() + 1),
                selectedBook,
                selectedMember);

        loans.add(loan);

        notificationService.sendNotification(
                selectedMember,
                "You borrowed: " + selectedBook.getTitle());
    }

    // Return Book
    public void returnBook(String loanId) {

        for (Loan loan : loans) {

            if (loan.getId().equals(loanId)) {

                loan.setReturnDate(LocalDate.now());

                loan.getBook().returnBook();

                long daysLate = ChronoUnit.DAYS.between(
                        loan.getDueDate(),
                        loan.getReturnDate());

                double fine = fineCalculator.calculateFine(
                        loan.getMember().getMemberType(),
                        (int) daysLate);

                loan.setFineAmount(fine);

                if (fine > 0) {

                    System.out.println("Fine: Rs. " + fine);
                }

                System.out.println(
                        "Loan returned: " + loanId);

                return;
            }
        }

        System.out.println("Loan not found.");
    }

    // Send Overdue Notification
    public void sendOverdueNotification(Loan loan) {

        if (loan.getReturnDate() == null &&
                LocalDate.now().isAfter(loan.getDueDate())) {

            notificationService.sendNotification(
                    loan.getMember(),
                    "Your borrowed book is overdue: " +
                            loan.getBook().getTitle());
        }
    }

    public List<Loan> getLoans() {
        return loans;
    }
}