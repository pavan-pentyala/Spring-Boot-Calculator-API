package com.learnJava.springdemo.service;

import com.learnJava.springdemo.service.ArthemeticOperation;
import org.springframework.stereotype.Service;

@Service
public class Multiplication implements ArthemeticOperation {



    @Override
    public double performOperation(double a, double b) {
        return a*b;
    }


}