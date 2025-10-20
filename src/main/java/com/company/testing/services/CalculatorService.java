package com.company.testing.services;

public class CalculatorService {
    public int add(int a, int b) {
        return a + b;
    }

    public int stringLength(String input) {
        return input == null ? 0 : input.length();
    }

    public int divide(int a, int b){
        if(b == 0){
            throw new ArithmeticException("/ by zero");
        }
        return a/b;
    }
}
