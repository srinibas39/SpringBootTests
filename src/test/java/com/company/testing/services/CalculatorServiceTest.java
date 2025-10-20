package com.company.testing.services;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorServiceTest {

    private final CalculatorService calculatorService = new CalculatorService();

    @BeforeAll
    static void beforeAll(){
        System.out.println("Before all , Run Once");
    }

    @BeforeEach
    public void beforeEach(){
        System.out.println("Before each , Run Once");
    }

    @DisplayName( "Test Addition")
    @Test
     void testAdd(){
        int result = calculatorService.add(4,5);
        assertEquals(9,result,"Addition should return sum of two nos");
        assertNotEquals(10,result,"Addition should not return sum of two nos");

    }

    @DisplayName("Test Divison")
    @Test
    void testDivide(){
        int result = calculatorService.divide(10,2);
        assertEquals(5,result,"Division should return quotient of two nos");
    }


    @DisplayName("Test String Length")
    @Test
    void testStringLength(){
        int result = calculatorService.stringLength("Hello");
        assertEquals(5,result,"Length of string should be 5");
    }

    @AfterEach
    void tearDown(){
        System.out.println("After each test, clean uo");
    }

    @AfterAll
    static void afterAll(){
        System.out.println("After all tests, run once");
    }

    @Disabled("Implement later")
    @Test
    void pendingFeature(){
        System.out.println("Pending Feature");
    }

    @DisplayName("Test Division by Zero")
    @Test
    void testDivideByZero(){
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> calculatorService.divide(1,0));
        Assertions.assertEquals("/ by zero",exception.getMessage());
    }



}
