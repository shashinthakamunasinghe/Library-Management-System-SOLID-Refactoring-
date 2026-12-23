
import java.time.LocalDate;

public class Loan {

    private String id;

    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    private double fineAmount;

    private Book book;
    private Member member;

    // Constructor
    public Loan(String id, Book book, Member member) {

        this.id = id;

        this.book = book;
        this.member = member;

        this.borrowDate = LocalDate.now();

        // Default borrowing period: 14 days
        this.dueDate = borrowDate.plusDays(14);

        this.returnDate = null;

        this.fineAmount = 0.0;
    }

    // Calculate Fine
    public double calculateFine() {

        if (returnDate == null) {

            return 0.0;
        }

        long daysLate = java.time.temporal.ChronoUnit.DAYS
                .between(dueDate, returnDate);

        if (daysLate > 0) {

            fineAmount = daysLate * 10.0;

        } else {

            fineAmount = 0.0;
        }

        return fineAmount;
    }

    // Send Overdue Notification
    public void sendOverdueNotification() {

        System.out.println(
            "Overdue notification for: " + member.getName()
        );
    }

    // Save Loan
    public void saveToDatabase() {

        System.out.println("Loan saved: " + id);
    }

    // Getters
    public String getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getFineAmount() {
        return fineAmount;
    }

    // Set Return Date
    public void setReturnDate(LocalDate returnDate) {

        this.returnDate = returnDate;
    }
}
