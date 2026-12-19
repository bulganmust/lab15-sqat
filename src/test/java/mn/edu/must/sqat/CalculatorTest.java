package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: тэгээр үржүүлэх")
    void multiplyZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    @DisplayName("divide: энгийн хуваалт")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: бүхэл тоон хуваалт")
    void divideTruncated() {
        assertEquals(2, calc.divide(7, 3));
    }

    @Test
    @DisplayName("divide: тэгээр хуваах")
    void divideByZero() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", exception.getMessage());
    }

    @Test
    @DisplayName("divide: сөрөг хүртвэр")
    void divideNegativeDividend() {
        assertEquals(-2, calc.divide(-7, 3));
    }

    @Test
    @DisplayName("divide: сөрөг хуваарь")
    void divideNegativeDivisor() {
        assertEquals(-2, calc.divide(7, -3));
    }

    @Test
    @DisplayName("multiply: хоёр сөрөг тоо")
    void multiplyTwoNegatives() {
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    @DisplayName("divide: тэгийг хуваах")
    void divideZeroDividend() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("percentOf: энгийн хувь")
    void percentBasic() {
        assertEquals(25.0, calc.percentOf(1, 4), 0.000001);
    }

    @Test
    @DisplayName("percentOf: хуваарь тэг")
    void percentZeroDenominator() {
        assertEquals(0.0, calc.percentOf(10, 0), 0.000001);
    }

    @Test
    @DisplayName("percentOf: бутархай хувь")
    void percentFractional() {
        assertEquals(100.0 / 3, calc.percentOf(1, 3), 0.000001);
    }

    @Test
    @DisplayName("percentOf: хүртвэр тэг")
    void percentZeroNumerator() {
        assertEquals(0.0, calc.percentOf(0, 5), 0.000001);
    }
}
