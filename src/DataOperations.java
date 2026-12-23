
import java.util.List;

public interface DataOperations {

    void saveAll(
            List<Book> books,
            List<Member> members,
            List<Loan> loans);
}
