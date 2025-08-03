package otp_generator.otp_generator.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public   void sendOtpEmail(String toEmail , String otp){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Your Otp is  ");
        message.setText("Your otp is ::"+ otp);
        message.setFrom("baljeetcool890@gmail.com");

        mailSender.send(message);

        System.out.print("Your otp is :"+ toEmail);


    }


}
