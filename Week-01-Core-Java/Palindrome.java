class Palindrome {
    public static void main(String[] args) {
        String name = "madama";
        int i = 0, j = name.length() - 1;
        while (i < j) {
            if (name.charAt(i) != name.charAt(j)) {
                System.out.println("Not Palindrome");
                return;
            }
            i++;
            j--;
        }

        System.out.println("Palindrome");
    }
}
