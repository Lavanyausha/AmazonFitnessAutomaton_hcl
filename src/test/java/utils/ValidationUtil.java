package utils;

public class ValidationUtil {

    public static boolean isValid(String value) {

        return value != null &&
                !value.trim().isEmpty();
    }
}