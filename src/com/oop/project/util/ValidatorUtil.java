package util;

import exception.InvalidCredentialException;
import java.util.regex.Pattern;

/**
 * Utility validation helpers for applicant inputs and credential strength checks.
 */
public final class ValidatorUtil {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\d{10}$");
    private static final int MIN_PASSWORD_LENGTH = 8;

    private ValidatorUtil() {
        // Prevent instantiation
    }

    public static void validateEmail(String email) throws InvalidCredentialException {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidCredentialException("Invalid email format.");
        }
    }

    public static void validatePhone(String phone) throws InvalidCredentialException {
        if (phone == null || !PHONE_PATTERN.matcher(phone).matches()) {
            throw new InvalidCredentialException("Phone must contain exactly 10 digits.");
        }
    }

    /**
     * Evaluate password strength and enforce minimal rules.
     *
     * Rules (FR-2.1):
     * - At least 2 uppercase letters
     * - At least 3 lowercase letters
     * - At least 1 digit
     * - Minimum length requirement
     *
     * If a rule fails, an InvalidCredentialException is thrown (FR-2.3).
     * Otherwise returns "Strong" / "Moderate" / "Weak" (FR-2.4).
     */
    public static String evaluateCredentialStrength(String password) throws InvalidCredentialException {
        if (password == null) {
            throw new InvalidCredentialException("Password must not be null.");
        }

        int upper = 0;
        int lower = 0;
        int digit = 0;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                upper++;
            } else if (Character.isLowerCase(c)) {
                lower++;
            } else if (Character.isDigit(c)) {
                digit++;
            }
        }

        if (password.length() < MIN_PASSWORD_LENGTH || upper < 2 || lower < 3 || digit < 1) {
            throw new InvalidCredentialException("Password does not meet minimum complexity requirements.");
        }

        boolean longLength = password.length() >= 12;
        boolean extraUpper = upper >= 3;
        boolean extraLower = lower >= 4;
        boolean extraDigit = digit >= 2;

        if (longLength && extraUpper && extraLower && extraDigit) {
            return "Strong";
        } else if (password.length() >= 10) {
            return "Moderate";
        } else {
            return "Weak";
        }
    }
}
