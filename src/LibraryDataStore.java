import java.util.List;

public class LibraryDataStore implements DataOperations {

    private DatabaseOperations database;

    public LibraryDataStore(DatabaseOperations database) {
        this.database = database;
    }

    @Override
    public void saveAll(
            List<Book> books,
            List<Member> members,
            List<Loan> loans) {
        database.connect();

        database.executeQuery("SAVE ALL BOOKS");
        database.executeQuery("SAVE ALL MEMBERS");
        database.executeQuery("SAVE ALL LOANS");

        System.out.println("All library data saved.");
    }
}