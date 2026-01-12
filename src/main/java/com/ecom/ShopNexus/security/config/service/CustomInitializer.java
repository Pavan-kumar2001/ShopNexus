package com.ecom.ShopNexus.security.config.service;

import com.ecom.ShopNexus.security.config.entity.enums.Roles;
import com.ecom.ShopNexus.user.entity.Users;
import com.ecom.ShopNexus.user.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class CustomInitializer {

    @Bean
    public CommandLineRunner createAdminUser(UserRepository userRepository, PasswordEncoder passwordEncoder){
        return  args -> {
            if(userRepository.findByUserName("admin").isEmpty()){
                Users admin=new Users();
                admin.setUserName("admin");
                admin.setPassword(passwordEncoder.encode("admin@123"));
                admin.setRole(Roles.ADMIN);

                userRepository.save(admin);
                System.out.println("Default Admin Created");
            }

            if(userRepository.findByUserName("user").isEmpty()){
                Users user=new Users();
                user.setUserName("user");
                user.setPassword(passwordEncoder.encode("user@123"));
                user.setRole(Roles.USER);

                userRepository.save(user);
                System.out.println("Default User Created");
            }
        };
    }

}
