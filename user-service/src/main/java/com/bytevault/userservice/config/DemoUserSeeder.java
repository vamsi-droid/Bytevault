package com.bytevault.userservice.config;

import com.bytevault.userservice.entity.Role;
import com.bytevault.userservice.entity.User;
import com.bytevault.userservice.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Creates the demo USER account (buyer / buyer123) when SEED_DEMO_DATA=true,
 * so a fresh hosted deployment has the same demo accounts as the local one.
 * Off by default.
 */
@Component
public class DemoUserSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoUserSeeder.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final boolean enabled;

    public DemoUserSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder,
                          @Value("${SEED_DEMO_DATA:false}") boolean enabled) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.enabled = enabled;
    }

    @Override
    public void run(String... args) {
        if (!enabled || userRepository.existsByUsername("buyer")) {
            return;
        }
        userRepository.save(new User("buyer", passwordEncoder.encode("buyer123"), "buyer@bytevault.local", Role.USER));
        log.info("Created demo USER account 'buyer'");
    }
}
