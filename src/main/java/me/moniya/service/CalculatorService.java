package me.moniya.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService implements CalculatorInterface {

    @Override
    public double add(double a, double b) {
        validateInputs(a, b);
        double result = a + b;
        System.out.println("The sum of " + a + " and " + b + " is: " + result);
        return result;
    }

    @Override
    public double subtract(double a, double b) {
        validateInputs(a, b);
        double result = a - b;
        System.out.println("The subtraction of " + a + " and " + b + " is: " + result);
        return result;
    }

    @Override
    public double multiply(double a, double b) {
        validateInputs(a, b);
        double result = a * b;
        System.out.println("The multiplication of " + a + " and " + b + " is: " + result);
        return result;
    }

    @Override
    public double divide(double a, double b) {
        validateInputs(a, b);
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        double result = a / b;
        System.out.println("The division of " + a + " and " + b + " is: " + result);
        return result;
    }

    private void validateInputs(double a, double b) {
        if (Double.isNaN(a) || Double.isNaN(b)) {
            throw new IllegalArgumentException("Input values cannot be NaN");
        }
        if (Double.isInfinite(a) || Double.isInfinite(b)) {
            throw new IllegalArgumentException("Input values cannot be infinite");
        }
    }
}