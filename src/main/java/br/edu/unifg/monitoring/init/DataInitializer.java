package br.edu.unifg.monitoring.init;

import br.edu.unifg.monitoring.domain.Role;
import br.edu.unifg.monitoring.domain.User;
import br.edu.unifg.monitoring.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner init(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User u = new User();
                u.setUsername("admin");
                u.setPassword(passwordEncoder.encode("admin123"));
                u.setRoles(Set.of(Role.ROLE_ADMIN, Role.ROLE_USER));
                userRepository.save(u);
                System.out.println("Created default admin/admin123");
            }
        };
    }
}
