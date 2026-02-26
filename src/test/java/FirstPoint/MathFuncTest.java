package FirstPoint;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class MathFuncTest {

    private static final double EPSILON = 1e-10;
    private static final double DELTA = 1e-7;

    @Test
    @DisplayName("x = -1: результат должен быть PI")
    void testLowerBound() {
        double result = MathFunc.calculate(-1, EPSILON);
        assertEquals(Math.PI, result, DELTA, "arccos(-1) должен быть PI");
    }

    @Test
    @DisplayName("x = 1: результат должен быть 0")
    void testUpperBound() {
        double result = MathFunc.calculate(1, EPSILON);
        assertEquals(0.0, result, DELTA, "arccos(1) должен быть 0");
    }

    @ParameterizedTest(name = "arccos({0}) = {1}")
    @CsvSource({
            "-1.0, 3.141592653589793",
            "-0.5, 2.0943951023931957",
            " 0.0, 1.5707963267948966",
            " 0.5, 1.0471975511965979",
            " 1.0, 0.0"
    })
    @DisplayName("Проверка известных точных значений")
    void testKnownValues(double x, double expected) {
        double result = MathFunc.calculate(x, EPSILON);
        assertEquals(expected, result, DELTA,
                () -> String.format("arccos(%f) должно быть %f", x, expected));
    }

    @ParameterizedTest(name = "arccos({0})")
    @ValueSource(doubles = {-0.9, -0.75, -0.5, -0.25, 0, 0.25, 0.5, 0.75, 0.9})
    @DisplayName("Сравнение с эталонным Math.acos")
    void testAgainstMathAcos(double x) {
        double result = MathFunc.calculate(x, EPSILON);
        double expected = Math.acos(x);
        assertEquals(expected, result, DELTA,
                () -> String.format("arccos(%f) отличается от эталона", x));
    }

    @Test
    @DisplayName("Проверка влияния epsilon на точность")
    void testEpsilonEffect() {
        double x = 0.5;
        double precise = MathFunc.calculate(x, EPSILON);
        double rough = MathFunc.calculate(x, 1e-3);
        assertTrue(Math.abs(precise - Math.acos(x)) < Math.abs(rough - Math.acos(x)),
                "Меньший epsilon должен давать более точный результат");
    }

    @Test
    @DisplayName("x < -1 должно выбрасывать исключение")
    void testXLessThanMinusOne() {
        assertThrows(IllegalArgumentException.class,
                () -> MathFunc.calculate(-1.1, EPSILON),
                "Значение меньше -1 недопустимо");
    }

    @Test
    @DisplayName("x > 1 должно выбрасывать исключение")
    void testXGreaterThanOne() {
        assertThrows(IllegalArgumentException.class,
                () -> MathFunc.calculate(1.1, EPSILON),
                "Значение больше 1 недопустимо");
    }

    @Test
    @DisplayName("epsilon <= 0 должно выбрасывать исключение")
    void testNonPositiveEpsilon() {
        assertThrows(IllegalArgumentException.class,
                () -> MathFunc.calculate(0, 0.0),
                "epsilon должен быть положительным");
    }

}
