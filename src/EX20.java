public class EX20 {
    public static boolean isStrongPassword(String password) {
        if (password.length() < 9) {
            return false;
        }

        int digitCount = 0;
        int specialCount = 0;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (ch >= '0' && ch <= '9') {
                digitCount++;
            }

            if (ch == '$' || ch == '%' || ch == '&' || ch == '!') {
                specialCount++;
            }
        }

        return digitCount >= 2 && specialCount == 1;
    }

}
