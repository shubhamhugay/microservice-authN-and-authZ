package com.wee4u.auth.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.wee4u.auth.entity.Users;
import com.wee4u.auth.enums.Role;
import com.wee4u.auth.repository.UserDetailsRepository;

@Component
public class UserInitializer {

    @Bean
    public CommandLineRunner createAdminUser(UserDetailsRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                Users admin = new Users();
                admin.setUsername("admin");
                admin.setFirstName("roger");
                admin.setLastName("H");
                admin.setEmail("rogerh@gmail.com");
                admin.setPhoneNo("9421028568");
                
                admin.setPassword(passwordEncoder.encode("password")); // Securely store password
                admin.setRole(Role.ADMIN);

                userRepository.save(admin);
                System.out.println("Default admin user created!");
            }
            if (userRepository.findByUsername("shubham101").isEmpty()) {
                Users user = new Users();
                user.setUsername("shubham101");
                user.setFirstName("shubham");
                user.setLastName("hugay");
                user.setEmail("shubhamhugay@gmail.com");
                user.setPhoneNo("7020976150");
                
                user.setPassword(passwordEncoder.encode("password")); // Securely store password
                user.setRole(Role.USER);

                userRepository.save(user);
                System.out.println("Default normal user created!");
            }
        };
    }
}