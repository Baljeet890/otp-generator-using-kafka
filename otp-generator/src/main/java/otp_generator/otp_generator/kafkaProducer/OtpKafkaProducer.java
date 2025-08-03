package otp_generator.otp_generator.kafkaProducer;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service

public class OtpKafkaProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;

    private static final String TOPIC = "user-otp";

    public OtpKafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOtpMessage(String message) {
        kafkaTemplate.send(TOPIC, message);
        System.out.print("I am in producer-------------"+ kafkaTemplate.send(TOPIC, message));
    }


}
