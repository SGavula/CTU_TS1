package org.example;

import cz.cvut.fel.ts1.Factorial;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FactorialTests {
    // Metóda do ktorej píšeme test, tak má anotáciu test
    // Metódy pri testách sú void a public
    // Naming je dôležitý, väčšinou názovMetódy_vstupy_výstupy
    // Ak toto bude v gitlabe repositáry, tak za to bude bodík (názov repozitára názov predmetu a cvičenie)
    @Test
    public void factorialRecursive_inputZero_returnOne() {
        // Declaration part
        int inputValue = 0;
        int expectedValue = 1;
        // Ak by sme nemali metody staticke, tak by tu este prisla konstrukcia tej triedy

        // Execution part
        int result = Factorial.factorialIterative(inputValue);

        // Evaluation part
        Assertions.assertEquals(expectedValue, result);
    }
}
