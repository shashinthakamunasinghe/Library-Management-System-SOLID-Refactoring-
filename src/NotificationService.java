public class NotificationService
        implements NotificationOperations {

    private EmailOperations emailService;

    public NotificationService(EmailOperations emailService) {
        this.emailService = emailService;
    }

    @Override
    public void sendEmail(String to, String message) {
        emailService.sendEmail(to, message);
    }

    @Override
    public void sendSMS(String phoneNumber, String message) {

        System.out.println("\nSending SMS...");
        System.out.println("To: " + phoneNumber);
        System.out.println("Message: " + message);
        System.out.println("SMS sent successfully.");
    }

    public void sendNotification(Member member, String message) {
        sendEmail(member.getEmail(), message);
    }
}