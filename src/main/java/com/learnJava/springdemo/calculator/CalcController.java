package com.learnJava.springdemo.calculator;

import com.learnJava.springdemo.model.CalculationRecord;
import com.learnJava.springdemo.model.Result;
import com.learnJava.springdemo.registration.CalculatorService;
import com.learnJava.springdemo.repository.CalculationRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;

@RestController
@RequestMapping("calculate")
public class CalcController {

    private CalculatorService calculatorService;
    private CalculationRepository calculationRepository;
    @Autowired
    public CalcController(CalculatorService calculatorService, CalculationRepository calculationRepository){
        this.calculatorService = calculatorService;
        this.calculationRepository = calculationRepository;
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public Result handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return new Result("unknown", "Invalid input. Only numbers are allowed.");
    }

//    @ExceptionHandler(ArithmeticException.class)
//    public Result handleDivideByZero(ArthemeticOperation ex) {
//        return new Result("unknown", "Invalid inputs, couldn't perform operation as the denominator is 0.");
//    }

    @GetMapping("/add")
    public Result getAddition(@RequestParam double a, @RequestParam double b){
        return calculatorService.add(a,b);
    }

    @GetMapping("/subtract")
    public Result getSubtraction(@RequestParam double a, @RequestParam double b){
        return calculatorService.subtraction(a,b);
    }

    @GetMapping("/multiply")
    public Result getMultiplication(@RequestParam double a, @RequestParam double b){
        return calculatorService.multiplication(a,b);
    }

    @GetMapping("/divide")
    public Result getDivison(@RequestParam double a, @RequestParam double b){
        return calculatorService.division(a,b);
    }

    @GetMapping("/history")
    public List<CalculationRecord> getCalculationHistory(){
        return calculationRepository.findAll();
    }
}
