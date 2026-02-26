package FirstPoint;

public class MathFunc {

    public static double calculate(double x, double epsilon){
        if (epsilon <= 0) {
            throw new IllegalArgumentException("Точность должна быть положительной");
        }
        if (x < -1 || x > 1) {
            throw new IllegalArgumentException("x вне области определения [-1, 1]");
        }
        if (x == 1.0) {
            return 0.0;
        }
        if (x == -1.0) {
            return Math.PI;
        }
        double arcsin = computeArcsin(x, epsilon);
        return (Math.PI/2) - arcsin;
    }

    private static double computeArcsin(double x, double epsilon) {
        double sum = x;
        double term = x;
        int n = 0;
        while (Math.abs(term) > epsilon) {
            n++;
            term *= x * x * (2*n - 1) * (2*n - 1) / (2.0 * n * (2*n + 1));
            sum += term;
        }
        return sum;
    }
}
