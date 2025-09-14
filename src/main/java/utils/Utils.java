package utils;

public class Utils {
    public static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }
}
