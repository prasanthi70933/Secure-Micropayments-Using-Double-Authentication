
package app;

import auth.*;
import crypto.*;
import payment.*;
import db.*;

public class MainApp {
    public static void main(String[] args) {
        try {
            RSAUtil rsa = new RSAUtil();
            String otp = OTPService.generateOTP();
            System.out.println("Generated OTP: " + otp);

            if (Authenticator.verify("password123", otp)) {
                System.out.println("Authentication successful");

                if (PaymentProcessor.process(500)) {
                    byte[] encrypted = rsa.encrypt("Payment of 500 processed");
                    String decrypted = rsa.decrypt(encrypted);
                    Database.saveTransaction(decrypted);
                }
            } else {
                System.out.println("Authentication failed");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
