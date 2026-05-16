package com.abbtech.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SimpleCalculatorTest {

    private SimpleCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new SimpleCalculator();
    }

    @Test
    void add_WithNormalNumbers_ReturnsSum() {
        assertEquals(7, calculator.add(3, 4));
    }

    @Test
    void divide_WithValidNumbers_ReturnsQuotient() {
        assertEquals(5, calculator.divide(10, 2));
    }

    @Test
    void divide_WhenDividingByZero_ThrowsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10, 0)
        );

        assertEquals("Division by zero is not allowed", exception.getMessage());
    }

    @Test
    void isEven_WithEvenNumber_ReturnsTrue() {
        assertTrue(calculator.isEven(8));
    }

    @Test
    void isEven_WithOddNumber_ReturnsFalse() {
        assertFalse(calculator.isEven(7));
    }

    @ParameterizedTest
    @ValueSource(ints = {-10, -2, 0, 2, 12})
    void isEven_WithEvenNumbers_ReturnsTrue(int number) {
        assertTrue(calculator.isEven(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {-9, -1, 1, 7, 15})
    void isEven_WithOddNumbers_ReturnsFalse(int number) {
        assertFalse(calculator.isEven(number));
    }

    @ParameterizedTest
    @CsvSource({
            "1, 2, 3",
            "-1, -2, -3",
            "-5, 3, -2",
            "0, 9, 9"
    })
    void add_WithCsvSource_ReturnsSum(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b));
    }

    @ParameterizedTest
    @CsvSource({
            "2, 3, 6",
            "-2, 3, -6",
            "-2, -3, 6",
            "0, 5, 0",
            "7, 0, 0"
    })
    void multiply_WithCsvSource_ReturnsProduct(int a, int b, int expected) {
        assertEquals(expected, calculator.multiply(a, b));
    }
}
