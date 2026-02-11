import hw2.Calculator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.beans.BeanProperty;

public class CalculatorTest {

    static Calculator calc;

    @BeforeAll
    public static void initCalculator() { calc = new Calculator(); }

    @Test
    public void add_FivePlusTwo_7() {
        // Act
        int result = calc.add(5, 2);

        // Assert
        Assertions.assertEquals(7, result);
    }

    @Test
    public void subtract_FiveMinusTwo_3() {
        // Act
        int result = calc.subtract(5, 2);

        // Assert
        Assertions.assertEquals(3, result);
    }

    @Test
    public void multiply_FiveTimesTwo_10() {
        // Act
        int result = calc.multiply(5, 2);

        // Assert
        Assertions.assertEquals(10, result);
    }

    @Test
    public void divide_FiveDividedByTwo_2() {
        // Act
        int result = calc.divide(5, 2);

        // Assert
        Assertions.assertEquals(2, result);
    }

    @Test
    public void divide_FiveDividedByZero_exception() {
        // Act
        Exception exception = Assertions.assertThrows(Exception.class, () -> calc.divide(5, 0));

        String expectedMessage = "/ by zero";
        String actualMessage = exception.getMessage();

        // Assert
        Assertions.assertEquals(expectedMessage, actualMessage);
    }

}
