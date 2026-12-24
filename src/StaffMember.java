
public class StaffMember extends Member {

    public StaffMember(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getMemberType() {
        return "Staff";
    }

    @Override
    public int getMaxBorrowLimit() {
        return 5;
    }

    @Override
    public int getLoanDurationDays() {
        return 30;
    }
}
