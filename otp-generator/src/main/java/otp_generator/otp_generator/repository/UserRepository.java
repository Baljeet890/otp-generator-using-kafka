package otp_generator.otp_generator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import otp_generator.otp_generator.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
