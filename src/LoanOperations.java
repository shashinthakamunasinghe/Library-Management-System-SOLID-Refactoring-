
public interface LoanOperations {

    void borrowBook(String memberId, String bookId);

    void returnBook(String loanId);
}
