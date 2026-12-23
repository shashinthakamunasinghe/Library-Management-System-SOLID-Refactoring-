
public class NotificationService implements NotificationOperations {

    private EmailService emailService;

    public NotificationService() {
        emailService = new EmailService();
    }

    @Override
    public void sendEmail(String to, String message) {

        emailService.sendEmail(to, message);
    }

    @Override
    public void sendSMS(String phone, String message) {

        System.out.println("\nSending SMS...");
        System.out.println("To: " + phone);
        System.out.println("Message: " + message);
        System.out.println("SMS sent successfully.");
    }

    public void sendNotification(Member member, String message) {

        sendEmail(member.getEmail(), message);
    }
}
