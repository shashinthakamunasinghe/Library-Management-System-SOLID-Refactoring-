public interface FinePolicy {

    boolean supports(String memberType);

    double calculateFine(int daysLate);
}