package com.learnJava.springdemo;

import com.learnJava.springdemo.registration.UserRegistrationService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringdemoApplication {

    public static void main(String[] args) {

        // ← This IS the Spring Container — the automated supplier system
        ApplicationContext context = SpringApplication.run(SpringdemoApplication.class, args);

        // ← Ask the container for the bean — don't use 'new'
        UserRegistrationService registrationService =
                context.getBean(UserRegistrationService.class);

        registrationService.register("Pavan");
    }
}