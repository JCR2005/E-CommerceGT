/*package e_comerce_gt.e_commerce_gt.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import e_comerce_gt.e_commerce_gt.model.User;
import e_comerce_gt.e_commerce_gt.repository.UserRepository;

@Component
public class PasswordBatchMigration implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        for (User u : userRepository.findAll()) {
            String current = u.getPassword();
            if (current == null) {
                continue;
            }
            if (!isProbablyBCrypt(current)) {
                String hashed = passwordEncoder.encode(current);
                u.setPassword(hashed);
                userRepository.save(u);
                System.out.println("Migrated user: " + u.getCorreo());
            } else {
                System.out.println("Already hashed: " + u.getCorreo());
            }
        }
        System.out.println("Password batch migration finished.");
    }

    private boolean isProbablyBCrypt(String s) {
        if (s == null) {
            return false;
        }
        return s.startsWith("$2a$") || s.startsWith("$2b$") || s.startsWith("$2y$");
    }

}
*/
