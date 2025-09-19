

import org.example.CalculatorService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private final CalculatorService calculatorService = new CalculatorService();

    @Test
    void testAdd() {
        double result = calculatorService.add(5, 3);
        assertEquals(8, result, "Addition result should be 8");
    }

    @Test
    void testSubtract() {
        double result = calculatorService.subtract(5, 3);
        assertEquals(2, result, "Subtraction result should be 2");
    }

    @Test
    void testMultiply() {
        double result = calculatorService.multiply(5, 3);
        assertEquals(15, result, "Multiplication result should be 15");
    }

    @Test
    void testDivide() {
        double result = calculatorService.divide(6, 3);
        assertEquals(2, result, "Division result should be 2");
    }

//    @Test
//    void testDivideByZero() {
//        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
//            calculatorService.divide(6, 0);
//        });
//        assertEquals("Division by zero is not allowed.", exception.getMessage());
//    }
}