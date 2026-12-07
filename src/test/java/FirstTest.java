import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FirstTest {

    @Test
    public void testAddition() {
        int a = 2;
        int b = 3;
        int expected = 5;
        int actual = a + b;

        // Если actual равен expected, тест пройдет (зеленый)
        assertEquals(expected, actual, "Сумма должна быть равна 5");
    }

    @Test
    public void testDivision() {
        // Этот тест упадет (красный), чтобы ты увидел, как это выглядит
        assertEquals(2, 10 / 3, "10/3 не равно 2");
    }
}