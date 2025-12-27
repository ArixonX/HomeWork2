public class EX10 {
public static boolean sameStartAndEnd(String s1, String s2) {
    if (s1.length() == 0 || s2.length() == 0) {
        return false;
    }

    char start1 = s1.charAt(0);
    char end1 = s1.charAt(s1.length() - 1);

    char start2 = s2.charAt(0);
    char end2 = s2.charAt(s2.length() - 1);

    return (start1 == start2) && (end1 == end2);
}
}
