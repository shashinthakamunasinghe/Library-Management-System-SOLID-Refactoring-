
public interface NotificationOperations {

    void sendEmail(String to, String message);

    void sendSMS(String phone, String message);
}
