public class EX13A {
public static int countContainedStrings(String[] arr, String target) {
    int count = 0;

    for (int i = 0; i < arr.length; i++) {
        if (arr[i].contains(target)) {
            count++;
        }
    }

    return count;
}
}
