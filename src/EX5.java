public class EX5 {
public static int upDownArray(int[] arr) {
    if (arr.length < 3) {
        return -1;
    }

    int i = 0;

    while (i < arr.length - 1 && arr[i] < arr[i + 1]) {
        i++;
    }

    if (i == 0 || i == arr.length - 1) {
        return -1;
    }

    int peak = i;

    while (i < arr.length - 1 && arr[i] > arr[i + 1]) {
        i++;
    }

    if (i == arr.length - 1) {
        return peak;
    }

    return -1;
}
}
