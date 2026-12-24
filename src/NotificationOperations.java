public interface NotificationOperations {
    void sendEmail(String to, String message);

    void sendSMS(String phoneNumber, String message);
}