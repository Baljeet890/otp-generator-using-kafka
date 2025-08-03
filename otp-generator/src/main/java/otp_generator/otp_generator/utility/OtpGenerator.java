package otp_generator.otp_generator.utility;

import java.util.Random;

public class OtpGenerator {

    public  static  String generateOtp(int length){
           String numbers = "012345678";
           Random random = new Random();
             StringBuilder otp = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            otp.append(numbers.charAt(random.nextInt(numbers.length())));
        }
        return otp.toString();
    }
}
