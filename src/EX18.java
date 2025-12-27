public class EX18 {
    public static String stringWithMoreChar(String s1, String s2, char ch) {
        int count1 = 0;
        int count2 = 0;

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) == ch) {
                count1++;
            }
        }

        for (int i = 0; i < s2.length(); i++) {
            if (s2.charAt(i) == ch) {
                count2++;
            }
        }

        if (count1 > count2) {
            return s1;
        } else if (count2 > count1) {
            return s2;
        } else {
            return s1 + s2;
        }
    }

}
