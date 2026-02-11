package org.example;

import hw2.Calculator;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello world!");
        Calculator calc = new Calculator();

        System.out.println("Addition: " + calc.add(5, 2));
        System.out.println("Subtraction: " + calc.subtract(5, 2));
        System.out.println("Multiplication: " + calc.multiply(5, 2));
        System.out.println("Division: " + calc.divide(5, 2));
        System.out.println("Division: " + calc.divide(5, 0));
    }
}