
import java.util.List;

public class ReportService implements ReportOperations {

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

    @Override
    public void generateReport() {

        System.out.println("\n===== Monthly Library Report =====");

        System.out.println("Total Books: " + books.size());

        System.out.println("Total Members: " + members.size());

        System.out.println("Total Loans: " + loans.size());
    }

    public void generateMonthlyReport() {
        generateReport();
    }
}
