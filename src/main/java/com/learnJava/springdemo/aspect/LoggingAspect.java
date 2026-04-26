package com.learnJava.springdemo.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;


@Aspect
@Component
public class LoggingAspect {


    //One Logger per class
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);
    @Pointcut("execution(* com.learnJava.springdemo.service.*.*(..)) " +
            "|| execution(* com.learnJava.springdemo.registration.CalculatorService.*(..))")
    public void myPointCut(){

    }


    @Around("myPointCut()")
    public Object logAround(ProceedingJoinPoint pjr) throws Throwable {


        long start = System.currentTimeMillis();
        Object targetResult = pjr.proceed();
        long end = System.currentTimeMillis();
        long timeTaken = end-start;
        // sout aren't used at all in production
        //System.out.println(STR."Execution time for \{pjr.getSignature().getDeclaringTypeName()}.\{pjr.getSignature().getName()}: \{timeTaken}");

        //Logger allow us to save to file, debug and a proper framework for loggin
        logger.info("Execution time for {}.{}: {}ms",
                pjr.getSignature().getDeclaringTypeName(),
                pjr.getSignature().getName(),
                timeTaken);

        return targetResult;
    }
}
