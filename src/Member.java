public abstract class Member {
    private String id;
    private String name;
    private String email;

    public Member(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public abstract String getMemberType();

    public abstract int getMaxBorrowLimit();

    public abstract int getLoanDurationDays();

    public void payFine(double amount) {
        System.out.println(name + " paid Rs. " + amount);
    }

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