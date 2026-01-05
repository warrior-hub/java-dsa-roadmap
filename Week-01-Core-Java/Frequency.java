public class Frequency {
    public static void main(String[] args) {
        String str = "bAnana";
        String newstr =str.toLowerCase();
        int[] ferq = new int[26];


        for (int i = 0; i < newstr.length(); i++) {
            char ch = newstr.charAt(i);
            ferq[ch-'a']++;  
        }

        for (int i = 0; i < 26; i++) {
            if (ferq[i]>0) {
                System.out.println((char)(i+'a') + "  " +ferq[i] );
            }
        }
    }
}
