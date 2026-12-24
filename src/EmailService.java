public class EmailService implements EmailOperations {

    @Override
    public void sendEmail(String to, String message) {

        System.out.println("\nSending Email...");
        System.out.println("To: " + to);
        System.out.println("Message: " + message);
        System.out.println("Email sent successfully.");
    }
}