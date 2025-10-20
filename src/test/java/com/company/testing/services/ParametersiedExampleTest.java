package com.company.testing.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class ParametersiedExampleTest {

    private final CalculatorService calculatorService = new CalculatorService();


    @ParameterizedTest
    @CsvSource({"1,2,3","2,3,5","10,11,12"})
    void testAddParameterised(int a, int b , int expected){
        int result = calculatorService.add(a,b);
        Assertions.assertEquals(expected,result);
    }
}
