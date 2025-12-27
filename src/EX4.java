public class EX4 {
public static boolean[] evenOddArray(int[] numbers) {
    boolean[] result = new boolean[numbers.length];

    for (int i = 0; i < numbers.length; i++) {
        if (numbers[i] % 2 == 0) {
            result[i] = true;
        } else {
            result[i] = false;
        }
    }

    return result;
}
}
