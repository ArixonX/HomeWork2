public class EX9 {
public static int[] countRelativeNumbers(int[] array, int number) {
    int[] result = new int[3];

    for (int i = 0; i < array.length; i++) {
        if (array[i] < number) {
            result[0]++;
        } else if (array[i] == number) {
            result[1]++;
        } else {
            result[2]++;
        }
    }

    return result;
}
}
