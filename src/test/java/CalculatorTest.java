import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    void testAdd() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void testSub() {
        assertEquals(1, calc.sub(3, 2));
    }

    @Test
    void testMul() {
        assertEquals(6, calc.mul(2, 3));
    }

    @Test
    void testDiv() {
        assertEquals(2, calc.div(4, 2));
    }
}
