package e_comerce_gt.e_commerce_gt;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import e_comerce_gt.e_commerce_gt.repository.UserRepository;

@SpringBootApplication
public class ECommerceGtApplication {

    public static void main(String[] args) {
        SpringApplication.run(ECommerceGtApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UserRepository userRepository) {
        return args -> {
            long count = userRepository.count();
            System.out.println("Cantidad de usuarios en la base: " + count);

            userRepository.findAll().forEach(u
                    -> System.out.println("Usuario: " + u.toString())
            );
        };
    }

}
