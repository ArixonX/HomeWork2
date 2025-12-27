public class EX8 {
public static int findIndexBySum(int[] array, int number) {
    int sum = 0;

    for (int i = 0; i < array.length; i++) {
        sum += array[i];

        if (sum > number) {
            return i;
        }
    }

    return -1;
}
}
