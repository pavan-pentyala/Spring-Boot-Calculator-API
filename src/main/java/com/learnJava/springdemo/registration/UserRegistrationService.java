package com.learnJava.springdemo.registration;

import com.learnJava.springdemo.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service                                        // ← Spring manages this too
public class UserRegistrationService {


    private NotificationService notificationService;

    @Autowired                                    // ← Spring: "inject the right bean here"
    public UserRegistrationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void register(String username) {
        System.out.println("Registering user: " + username);
        notificationService.send("Welcome, " + username + "!");
    }
}