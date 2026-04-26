package com.learnJava.springdemo.model;




public class CalculationRecord {

    private int calcId;
    private String operation;
    private double operandA;
    private double operandB;
    private double result;

    public CalculationRecord(int calcId, String operation, double operandA, double operandB, double result) {
        this.calcId = calcId;
        this.operation = operation;
        this.operandA = operandA;
        this.operandB = operandB;
        this.result = result;
    }

    public double getResult() {
        return result;
    }

    public void setResult(double result) {
        this.result = result;
    }

    public double getOperandB() {
        return operandB;
    }

    public void setOperandB(double operandB) {
        this.operandB = operandB;
    }

    public double getOperandA() {
        return operandA;
    }

    public void setOperandA(double operandA) {
        this.operandA = operandA;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public int getCalcId() {
        return calcId;
    }

    public void setCalcId(int calcId) {
        this.calcId = calcId;
    }

    @Override
    public String toString() {
        return "CalculationRecord{" +
                "calcId=" + calcId +
                ", operation='" + operation + '\'' +
                ", operandA=" + operandA +
                ", operandB=" + operandB +
                ", result=" + result +
                '}';
    }


}
