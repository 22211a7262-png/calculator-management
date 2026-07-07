package com.calculator;
import java.util.logging.Logger;

private static final Logger logger =
        Logger.getLogger(CalculatorApplication.class.getName());
public class CalculatorApplication {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        logger.info("Addition : "
        + calculator.add(20,10));

        logger.info("Subtraction : "
                + calculator.subtract(20,10));

        logger.info("Multiplication : "
                + calculator.multiply(20,10));

        logger.info("Division : "
                + calculator.divide(20,10));

    }

}