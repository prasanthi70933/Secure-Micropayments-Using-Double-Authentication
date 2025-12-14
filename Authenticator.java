
package auth;

public class Authenticator {
    public static boolean verify(String password, String otp) {
        // Demo validation logic
        return password.equals("password123") && otp.length() == 6;
    }
}
