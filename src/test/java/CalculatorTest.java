import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void add() {
        Calculator calculator = new Calculator();
        org.junit.jupiter.api.Assertions.assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void dif() {
        Calculator calculator = new Calculator();
        org.junit.jupiter.api.Assertions.assertEquals(2, calculator.dif(5, 3));
    }

    @Test
    void div() {
        Calculator calculator = new Calculator();
        org.junit.jupiter.api.Assertions.assertEquals(4, calculator.div(8, 2));
    }

    @Test
    void times() {
        Calculator calculator = new Calculator();
        org.junit.jupiter.api.Assertions.assertEquals(12, calculator.times(3, 4));
    }

    @Test
    void solver() {
        Calculator calculator = new Calculator();
        org.junit.jupiter.api.Assertions.assertEquals(67, calculator.solver());
    }
}