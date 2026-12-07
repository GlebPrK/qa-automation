import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    private int a;
    private int b;

    @BeforeEach
    public void setUp() {
        a = 6;
        b = 3;
        System.out.println("--- Подготовка данных: a=" + a + ", b=" + b + " ---");
    }

    @AfterEach
    public void tearDown() {
        System.out.println("--- Тест завершен ---");
    }

    @Test
    public void addTest() {
        assertEquals(a+b, Calculator.add(a, b), "Сумма должна быть 9");
    }
    @Test
    public void subtractTest() {
        assertEquals(a-b, Calculator.subtract(a, b), "Разность должна быть 3");
    }
    @Test
    public void multiplyTest() {
        assertEquals(a*b, Calculator.multiply(a, b), "Произведение должна быть 18");
    }
    @Test
    public void divideTest() {
        assertEquals((double) a/b, Calculator.divide(a, b), "Частное должна быть 2");
    }
    @Test
    public void zeroDivisionTest() {
        int b = 0;
        assertThrows(ArithmeticException.class, () -> {
            Calculator.divide(a, b);
        });
    }


}
