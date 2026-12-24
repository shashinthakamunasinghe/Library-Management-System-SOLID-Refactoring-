public interface DatabaseOperations {

    void connect();

    void executeQuery(String query);
}