import java.util.function.IntBinaryOperator;

@FunctionalInterface
interface MaxOfThree {
    int apply(int a, int b, int c);
}

public class Main {
    public static void main(String[] args) {
        task1Custom();
        task1BuiltIn();
    }

    public static void task1Custom() {
        MaxOfThree maxFinder = (a, b, c) -> Math.max(a, Math.max(b, c));
        int result = maxFinder.apply(12, 45, 7);
        System.out.println("custom max number: " + result);
    }

    public static void task1BuiltIn() {
        IntBinaryOperator maxOfTwo = (x, y) -> x > y ? x : y;
        int a = 12, b = 45, c = 7;
        int result = maxOfTwo.applyAsInt(a, maxOfTwo.applyAsInt(b, c));
        System.out.println("built-in max number: " + result);
    }
}
