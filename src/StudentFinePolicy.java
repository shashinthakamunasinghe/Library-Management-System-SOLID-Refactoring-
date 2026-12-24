public class StudentFinePolicy implements FinePolicy {

    @Override
    public boolean supports(String memberType) {
        return memberType.equalsIgnoreCase("Student");
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * 10.0;
    }
}