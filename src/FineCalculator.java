
import java.util.List;

public class FineCalculator implements FineOperations {

    private List<FinePolicy> finePolicies;

    public FineCalculator(List<FinePolicy> finePolicies) {
        this.finePolicies = finePolicies;
    }

    @Override
    public double calculateFine(String memberType, int daysLate) {

        if (daysLate <= 0) {
            return 0;
        }

        for (FinePolicy policy : finePolicies) {

            if (policy.supports(memberType)) {
                return policy.calculateFine(daysLate);
            }
        }

        throw new IllegalArgumentException(
                "No fine policy found for member type: " + memberType);
    }
}
