package com.roffer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void add_twoPositiveNumbers_returnsSum() {
        assertEquals(4, calculator.add(2, 2));
    }

    @Test
    void subtract_positiveNumbers_returnsDifference() {
        assertEquals(3, calculator.subtract(10, 7));
    }

    @Test
    void multiply_positiveNumbers_returnsProduct() {
        assertEquals(42, calculator.multiply(6, 7));
    }

    @Test
    void divide_validNumbers_returnsQuotient() {
        assertEquals(2.5, calculator.divide(5, 2), 0.0001);
    }

    @Test
    void divide_byZero_throwsIllegalArgumentException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10, 0)
        );
        assertEquals("Cannot divide by zero", exception.getMessage());
    }
}
