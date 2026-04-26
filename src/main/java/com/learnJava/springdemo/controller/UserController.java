package com.learnJava.springdemo.controller;

import com.learnJava.springdemo.model.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController// ← @Controller + @ResponseBody combined
public class UserController {

    @Value("${spring.application.name}")
    private String appName;
    @GetMapping("/users")                // ← Map HTTP GET /user to this method
    public List<User> getUser() {
        // Spring will automatically serialize this Java object to JSON
        List<User> userList = new ArrayList<>();
        userList.add(new User("Pavan",24,"pavanpentyala1809@gmail.com"));
        userList.add(new User("Kishan J",24,"kishanJ@gmail.com"));
        // return a list of JSON to the other side
        return userList;
    }

    @GetMapping("/info")                // ← Map HTTP GET /user to this method
    public String getInfo() {
        // Spring will automatically serialize this Java object to JSON
        return "App name: "+ appName;
    }
}
