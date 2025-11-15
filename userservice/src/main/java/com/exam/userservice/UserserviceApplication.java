package com.exam.userservice;

import com.exam.userservice.entity.User;
import com.exam.userservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UserserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner run(UserRepository userRepository) {
        return args -> {
            userRepository.save(new User("Achwak", "Amanouz", "achwak@example.com"));
            userRepository.save(new User("John", "Doe", "john@example.com"));
            userRepository.save(new User("Jane", "Smith", "jane@example.com"));
        };
    }
}
