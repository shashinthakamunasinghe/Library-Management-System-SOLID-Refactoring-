public class FineCalculator {

    public double calculateFine(
            String memberType, int daysLate) {

        double finePerDay;

        if (memberType.equalsIgnoreCase("Student")) {

            finePerDay = 10.0;

        } else if (memberType.equalsIgnoreCase("Staff")) {

            finePerDay = 5.0;

        } else {

            finePerDay = 20.0;
        }

        return Math.max(0, daysLate) * finePerDay;
    }
}