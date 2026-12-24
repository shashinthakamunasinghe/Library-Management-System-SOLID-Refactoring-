public class MySQLDatabase {

    public void connect() {
        System.out.println("Connected to MySQL Database.");
    }

    public void executeQuery(String query) {
        System.out.println("Executing SQL Query: " + query);
    }
}