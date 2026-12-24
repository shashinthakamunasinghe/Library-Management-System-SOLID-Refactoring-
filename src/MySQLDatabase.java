public class MySQLDatabase implements DatabaseOperations {

    @Override
    public void connect() {
        System.out.println("Connected to MySQL Database.");
    }

    @Override
    public void executeQuery(String query) {
        System.out.println("Executing SQL Query: " + query);
    }
}