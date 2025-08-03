package otp_generator.otp_generator.kafkaConsumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import otp_generator.otp_generator.service.EmailService;

@Service
public class OtpKafkaConsumer {

    private final EmailService emailService;

    public OtpKafkaConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(topics = "user-otp", groupId = "otp-group")
    public void listenOtpTopic(String message) {
        System.out.println("Received OTP message: " + message);

        // Format: email:otp (e.g., user@gmail.com:123456)
        try {


            String[] parts = message.split(":");
            if (parts.length == 2) {
                String email = parts[0];
                String otp = parts[1];
                System.out.println("I am iun email service------------------");
//            emailService.s(email, otp);
                emailService.sendOtpEmail(email, otp);

            }
        }
        catch (Exception e){
            System.err.println("Email sending failed: " + e.getMessage());
            e.printStackTrace();
        }

    }
}
