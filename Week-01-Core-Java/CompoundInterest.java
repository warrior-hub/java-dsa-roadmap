public class CompoundInterest {
    public static void main(String[] args) {
        String principal = "10000";
        String rate = "5.5";
        String time = "2";

        try {
            double p = Double.parseDouble(principal);
            double r = Double.parseDouble(rate);
            int t = Integer.parseInt(time);

            double amount = p * Math.pow(1 + r / 100, t);
            double ci = amount - p;
            System.out.printf("Compound Interest: %.2f%n", ci);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input format!");
        }

    }
}
