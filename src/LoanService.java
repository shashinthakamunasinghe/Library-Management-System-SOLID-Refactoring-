import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class LoanService implements LoanOperations {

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

    @Override
    public void borrowBook(String bookId, String memberId) {

        Book selectedBook = null;
        Member selectedMember = null;

        for (Book book : books) {
            if (book.getId().equals(bookId)) {
                selectedBook = book;
                break;
            }
        }

        for (Member member : members) {
            if (member.getId().equals(memberId)) {
                selectedMember = member;
                break;
            }
        }

        if (selectedBook == null) {
            System.out.println("Book not found.");
            return;
        }

        if (selectedMember == null) {
            System.out.println("Member not found.");
            return;
        }

        if (!selectedBook.isAvailable()) {
            System.out.println("Book is not available.");
            return;
        }

        long activeLoans = loans.stream()
                .filter(loan -> loan.getMember().getId().equals(memberId)
                        && loan.getReturnDate() == null)
                .count();

        if (activeLoans >= selectedMember.getMaxBorrowLimit()) {
            System.out.println("Maximum borrowing limit reached.");
            return;
        }

        selectedBook.borrow();

        String loanId = "L" + (loans.size() + 1);

        Loan loan = new Loan(
                loanId,
                selectedBook,
                selectedMember);

        loans.add(loan);

        notificationService.sendNotification(
                selectedMember,
                "You borrowed: " + selectedBook.getTitle());
    }

    @Override
    public void returnBook(String loanId) {

        for (Loan loan : loans) {

            if (loan.getId().equals(loanId)) {

                if (loan.getReturnDate() != null) {
                    System.out.println("This loan is already returned.");
                    return;
                }

                LocalDate returnDate = LocalDate.now();
                loan.setReturnDate(returnDate);

                loan.getBook().returnBook();

                long daysLate = ChronoUnit.DAYS.between(
                        loan.getDueDate(),
                        returnDate);

                if (daysLate > 0) {
                    double fine = fineCalculator.calculateFine(
                            loan.getMember().getMemberType(),
                            (int) daysLate);

                    loan.setFineAmount(fine);
                    loan.getMember().payFine(fine);
                } else {
                    System.out.println("No fine. Book returned on time.");
                }

                System.out.println("Loan returned: " + loanId);
                return;
            }
        }

        System.out.println("Loan not found.");
    }

    public void sendOverdueNotification(Loan loan) {
        notificationService.sendNotification(
                loan.getMember(),
                "Your book is overdue: " + loan.getBook().getTitle());
    }

    public List<Loan> getLoans() {
        return loans;
    }
}