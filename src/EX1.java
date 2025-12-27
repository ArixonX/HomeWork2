public class EX1 {
public static boolean hasGreaterNumber(int[] arr, int num) {
    for (int value : arr) {
        if (value > num) {
            return true;
        }
    }
    return false;
}
}

