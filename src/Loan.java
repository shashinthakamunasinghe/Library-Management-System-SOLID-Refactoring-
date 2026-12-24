import java.time.LocalDate;

public class Loan {
    private String id;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fineAmount;
    private Book book;
    private Member member;

    public Loan(String id, Book book, Member member) {
        this.id = id;
        this.book = book;
        this.member = member;

        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(member.getLoanDurationDays());
        this.returnDate = null;
        this.fineAmount = 0.0;
    }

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

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setFineAmount(double fineAmount) {
        this.fineAmount = fineAmount;
    }
}