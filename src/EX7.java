public class EX7 {
public static void multiplyEvenIndexesByThree(int[] arr) {
    for (int i = 0; i < arr.length; i++) {
        if (i % 2 == 0) {
            arr[i] *= 3;
        }
    }
}
}
