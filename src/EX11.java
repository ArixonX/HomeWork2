public class EX11 {
public static int countCharInStringArray(String[] arr, char ch) {
    int count = 0;

    for (int i = 0; i < arr.length; i++) {
        String current = arr[i];

        for (int j = 0; j < current.length(); j++) {
            if (current.charAt(j) == ch) {
                count++;
            }
        }
    }

    return count;
}
}
