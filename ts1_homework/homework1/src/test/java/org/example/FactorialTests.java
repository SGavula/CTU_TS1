package org.example;

import cz.cvut.fel.ts1.Factorial;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FactorialTests {
    @Test
    public void factorialRecursive_inputZero_returnOne() {
        // Declaration part
        int inputValue = 0;
        int expectedValue = 1;
        
        // Execution part
        int result = Factorial.factorialIterative(inputValue);

        // Evaluation part
        Assertions.assertEquals(expectedValue, result);
    }
}
