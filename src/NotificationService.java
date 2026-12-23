public class NotificationService {

    private EmailService emailService;

    public NotificationService() {

        emailService = new EmailService();
    }

    // Send Email
    public void sendEmail(String to, String message) {

        emailService.sendEmail(to, message);
    }

    // Send SMS
    public void sendSMS(String phone, String message) {

        System.out.println("\nSending SMS...");

        System.out.println("To: " + phone);

        System.out.println("Message: " + message);

        System.out.println("SMS sent successfully.");
    }

    // Send Notification
    public void sendNotification(Member member, String message) {

        sendEmail(member.getEmail(), message);
    }
}