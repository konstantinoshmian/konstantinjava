import java.util.List;
import java.util.function.UnaryOperator;

@FunctionalInterface
interface VatCalculator {
    double addVat(double price);
}

public class task27 {
    public static void main(String[] args) {
        List<Double> prices = List.of(100.0, 250.0, 500.0);

        VatCalculator customVat = price -> price * 1.20;
        List<Double> res1 = prices.stream()
                .map(customVat::addVat)
                .toList();
        System.out.println("custom vat prices: " + res1);

        UnaryOperator<Double> builtInVat = price -> price * 1.20;
        List<Double> res2 = prices.stream()
                .map(builtInVat)
                .toList();
        System.out.println("built-in vat prices: " + res2);
    }
}
