package com.example.gamesite.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.example.gamesite.entity.User;
import com.example.gamesite.repository.UserRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(UserRepository userRepository, BCryptPasswordEncoder encoder) {
        return args -> {
            // 管理者が存在しない場合のみ作成
            if (userRepository.findByUsername("admin").isEmpty()) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123")); // 初期パスワード
                admin.setRole("ROLE_ADMIN"); // 権限を設定
                userRepository.save(admin);
                System.out.println("Admin user created: admin/admin123");
            }
            
        };
    }
}
