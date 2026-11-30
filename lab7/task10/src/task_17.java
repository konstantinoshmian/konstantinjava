import java.util.function.Predicate;

@FunctionalInterface
interface TriangleChecker {
    boolean check(double a, double b, double c);
}

public class task_17 {
    public static void main(String[] args) {
        TriangleChecker isTriangleCustom = (a, b, c) -> a > 0 && b > 0 && c > 0
                && (a + b > c) && (a + c > b) && (b + c > a);
        boolean res1 = isTriangleCustom.check(3, 4, 5);
        System.out.println("custom triangle: " + res1);

        Predicate<double[]> isTriangleBuiltIn = sides -> sides[0] > 0 && sides[1] > 0 && sides[2] > 0
                && (sides[0] + sides[1] > sides[2])
                && (sides[0] + sides[2] > sides[1])
                && (sides[1] + sides[2] > sides[0]);
        double[] sides = {3, 4, 5};
        boolean res2 = isTriangleBuiltIn.test(sides);
        System.out.println("built-in triangle: " + res2);
    }
}
