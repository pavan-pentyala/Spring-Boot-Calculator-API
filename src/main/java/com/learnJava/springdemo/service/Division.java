package com.learnJava.springdemo.service;

import org.springframework.stereotype.Service;

@Service
public class Division implements ArthemeticOperation {

    @Override

    public double performOperation(double a, double b) {
        if (b == 0);

        return a/b;
    }


}