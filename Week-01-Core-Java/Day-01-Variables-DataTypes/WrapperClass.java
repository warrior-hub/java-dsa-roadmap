public class WrapperClass {
     public static void main(String[] args) {

        // 1. String to int
        String s1 = "12345";
        int num = Integer.parseInt(s1);
        System.out.println("Parsed int: " + num);

        // 2. Digit check
        String s2 = "12a3";
        boolean allDigits = true;

        for (char c : s2.toCharArray()) {
            if (!Character.isDigit(c)) {
                allDigits = false;
                break;
            }
        }
        System.out.println("All digits? " + allDigits);

        // 3. String to double
        String s3 = "45.67";
        double d = Double.parseDouble(s3);
        System.out.println("Parsed double: " + d);
    }
}
