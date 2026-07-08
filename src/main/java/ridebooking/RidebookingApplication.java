package ridebooking;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class RidebookingApplication {

    public static void main(String[] args) {
        SpringApplication.run(RidebookingApplication.class, args);
    }

    @Bean
    CommandLineRunner test(PasswordEncoder encoder) {
        return args -> {
            System.out.println("BCrypt Password: " + encoder.encode("12345"));
        };
    }
}