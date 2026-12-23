
public class Notification {

    private String id;
    private String message;
    private String type;

    // Constructor
    public Notification(String id, String message, String type) {

        this.id = id;
        this.message = message;
        this.type = type;
    }

    // Send Email
    public void sendEmail() {

        System.out.println("Email Notification: " + message);
    }

    // Send SMS
    public void sendSMS() {

        System.out.println("SMS Notification: " + message);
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
