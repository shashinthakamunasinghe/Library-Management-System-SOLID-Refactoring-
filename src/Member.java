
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

    public String getMemberType() {
        return memberType;
    }
}
