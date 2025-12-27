public class EX19 {
    public static String leastFreqChar(String str) {
        String result = str.substring(0, 1);
        int minCount = str.length();

        for (int i = 0; i < str.length(); i++) {
            String current = str.substring(i, i + 1);
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.substring(j, j + 1).equals(current)) {
                    count++;
                }
            }

            if (count < minCount) {
                minCount = count;
                result = current;
            }
        }

        return result;
    }

}
