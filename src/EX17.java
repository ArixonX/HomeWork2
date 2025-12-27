public class EX17 {
    public static int indexOfShortestString(String[] arr) {
        if (arr.length == 0) {
            return -1;
        }

        int minIndex = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i].length() < arr[minIndex].length()) {
                minIndex = i;
            }
        }

        return minIndex;
    }

}
