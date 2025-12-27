public class EX16 {
    public static void replaceAWithC(String[] arr) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i].contains("a")) {
            arr[i] = arr[i].replace('a', 'c');
        }
    }
}

}
