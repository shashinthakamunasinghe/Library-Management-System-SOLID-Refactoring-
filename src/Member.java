
public class Member {

    private String id;
    private String name;
    private String email;
    private String memberType;

    // Constructor
    public Member(String id, String name,
                  String email, String memberType) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.memberType = memberType;
    }

    // Borrow Book
    public void borrowBook(Book book) {
    
        if (book.isAvailable()) {
            book.borrow();
        } else {
            System.out.println("Cannot borrow this book.");
        }
    }
    // Pay Fine
    public void payFine(double amount) {

        System.out.println(name + " paid Rs. " + amount);
    }

    // Send Email
    public void sendEmail() {

        System.out.println("Email sent to: " + email);
    }

    // Save Member
    public void saveToDatabase() {

        System.out.println("Member saved: " + name);
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getMemberType() {
        return memberType;
    }
}
