public class Notification {

    private String id;
    private String message;
    private String type;

    public Notification(String id, String message, String type) {

        this.id = id;
        this.message = message;
        this.type = type;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public String getType() {
        return type;
    }
}