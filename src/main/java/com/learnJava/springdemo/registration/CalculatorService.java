package com.learnJava.springdemo.registration;

import com.learnJava.springdemo.model.Result;
import com.learnJava.springdemo.repository.CalculationRepository;
import com.learnJava.springdemo.service.ArthemeticOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class CalculatorService {


    private final ArthemeticOperation addition;

    private final ArthemeticOperation subtraction;

    private final ArthemeticOperation multiplication;

    private final ArthemeticOperation division;

    private final CalculationRepository calculationRepository;


    @Autowired
    public CalculatorService(@Qualifier("addition")ArthemeticOperation addition,
                             @Qualifier("division")ArthemeticOperation division,
                             @Qualifier("multiplication")ArthemeticOperation multiplication,
                             @Qualifier("subtraction") ArthemeticOperation subtraction,
                             CalculationRepository calculationRepository) {
        this.addition = addition;
        this.division = division;
        this.multiplication = multiplication;
        this.subtraction = subtraction;
        this.calculationRepository = calculationRepository;
    }


    public Result add(double a,double b){
        double result  = addition.performOperation(a,b);
        calculationRepository.save("add",a,b,result);
        return new Result("addition",result);
    }
    public Result subtraction(double a,double b){
        double result = subtraction.performOperation(a,b);
        calculationRepository.save("subtract",a,b,result);
        return new Result("subtraction",result);
    }
    public Result multiplication(double a,double b){
        double result = multiplication.performOperation(a,b);
        calculationRepository.save("multiply",a,b,result);
        return new Result("multiplication",result);
    }
    public Result division(double a,double b){
        if (b==0)
            return new Result("division", "Invalid inputs, couldn't perform operation as the denominator is 0.");

        double result = division.performOperation(a,b);
        calculationRepository.save("divide",a,b,result);
        return new Result("division",result);
    }
}
