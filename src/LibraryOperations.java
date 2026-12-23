public interface LibraryOperations {

    void addBook(Book book);

    void removeBook(String bookId);

    void registerMember(Member member);

    void borrowBook(String memberId, String bookId);

    void returnBook(String loanId);

    double calculateFine(String memberType, int daysLate);

    void sendEmail(String to, String message);

    void sendSMS(String phone, String message);

    void generateReport();

    void saveToDatabase();
}