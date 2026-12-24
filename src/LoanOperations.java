public interface LoanOperations {
    void borrowBook(String bookId, String memberId);

    void returnBook(String loanId);
}