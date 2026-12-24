
public abstract class Member {

    private String id;
    private String name;
    private String email;

    // Constructor
    public Member(String id, String name, String email) {

        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Abstract methods (LSP contract)
    public abstract String getMemberType();

    public abstract int getMaxBorrowLimit();

    public abstract int getLoanDurationDays();

    // Pay Fine
    public void payFine(double amount) {
        System.out.println(name + " paid Rs. " + amount);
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
}
