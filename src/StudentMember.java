
public class StudentMember extends Member {

    public StudentMember(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getMemberType() {
        return "Student";
    }

    @Override
    public int getMaxBorrowLimit() {
        return 3;
    }

    @Override
    public int getLoanDurationDays() {
        return 14;
    }
}
