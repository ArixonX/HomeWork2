public class EX6 {
public static int countTimes(int[] arr, int num) {
    int count = 0;

    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == num) {
            count++;
        }
    }

    return count;
}


}
