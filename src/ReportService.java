import java.util.List;

public class ReportService {

    private List<Book> books;
    private List<Member> members;
    private List<Loan> loans;

    public ReportService(
            List<Book> books,
            List<Member> members,
            List<Loan> loans) {

        this.books = books;
        this.members = members;
        this.loans = loans;
    }

    // Generate Monthly Report
    public void generateMonthlyReport() {

        System.out.println("Total Books: " + books.size());

        System.out.println("Total Members: " + members.size());

        System.out.println("Total Loans: " + loans.size());

        System.out.println("=================================");
    }
}