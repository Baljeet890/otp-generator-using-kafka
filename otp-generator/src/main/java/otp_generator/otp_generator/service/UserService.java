package otp_generator.otp_generator.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import otp_generator.otp_generator.kafkaConsumer.OtpKafkaConsumer;
import otp_generator.otp_generator.kafkaProducer.OtpKafkaProducer;
import otp_generator.otp_generator.model.User;
import otp_generator.otp_generator.repository.UserRepository;
import otp_generator.otp_generator.request.UserRequest;
import otp_generator.otp_generator.utility.OtpGenerator;

@Service

public class UserService {
      private  final UserRepository userRepository;
      private  final OtpKafkaProducer otpKafkaProducer;
      private  final OtpKafkaConsumer otpkafkaConsumer;

    public UserService(UserRepository userRepository, OtpKafkaProducer otpKafkaProducer, OtpKafkaConsumer otpkafkaConsumer) {
        this.userRepository = userRepository;
        this.otpKafkaProducer = otpKafkaProducer;
        this.otpkafkaConsumer = otpkafkaConsumer;
    }

    public String register(UserRequest request) {

        String otp = OtpGenerator.generateOtp(6);

        User user = User.builder()
                .email(request.getEmail())
                .otp(otp)
                .build();

        userRepository.save(user);

        //sending to kafaka
        String message = request.getEmail() + ":"+ otp;
        System.out.println("This is the message ------"+message);
        otpKafkaProducer.sendOtpMessage(message);
//        otpkafkaConsumer.listenOtpTopic(message);
          return "Otp generated Successfully";

    }
}
