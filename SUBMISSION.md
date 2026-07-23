# Submission answers for Coursera

## Prompt 1 — Unit tests + CI YAML

Paste this into the first box (tests, then dashes, then YAML):

```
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
-----
name: CI — Build and Test

on:
  push:
    branches: [ main, master ]
  pull_request:
    branches: [ main, master ]

jobs:
  build-and-test:
    runs-on: ubuntu-latest

    steps:
      - name: Checkout code
        uses: actions/checkout@v4

      - name: Set up JDK 17
        uses: actions/setup-java@v4
        with:
          java-version: '17'
          distribution: 'temurin'
          cache: maven

      - name: Build and run unit tests
        run: mvn -B test
```

## Prompt 2 — Success log

After you push and the workflow turns green, open Actions → latest run → “Build and run unit tests” and paste lines like:

```
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

## Prompt 3 — Scenario + learning

I tested a Calculator class with five unit tests covering add, subtract, multiply, divide, and division by zero. Each test asserts a single expected behavior in isolation.

I learned that CI automation catches broken tests on every push, so the team gets fast feedback without relying on someone remembering to run tests locally.

## Prompt 4 — Reflection

Why test in isolation?
Unit testing checks one piece of code at a time, so failures point to a specific method instead of a large system. That makes bugs easier to find and fix before they spread through the application.

How does CI help?
CI runs the same tests for every change, so everyone shares a consistent quality gate. Broken builds show up quickly, which improves reliability and helps teammates collaborate with confidence.
