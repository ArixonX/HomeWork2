public class EX13B {
public static String mergeAlternately(String s1, String s2) {
    String result = "";
    int minLength = Math.min(s1.length(), s2.length());

    for (int i = 0; i < minLength; i++) {
        result += s1.charAt(i);
        result += s2.charAt(i);
    }

    if (s1.length() > minLength) {
        result += s1.substring(minLength);
    } else if (s2.length() > minLength) {
        result += s2.substring(minLength);
    }

    return result;
}
}
