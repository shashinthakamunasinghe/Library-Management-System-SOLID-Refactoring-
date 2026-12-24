public class StaffFinePolicy implements FinePolicy {

    @Override
    public boolean supports(String memberType) {
        return memberType.equalsIgnoreCase("Staff");
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * 5.0;
    }
}