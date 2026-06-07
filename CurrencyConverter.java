import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, Double> rates = new HashMap<>();

        rates.put("USD", 1.0);
        rates.put("INR", 83.20);
        rates.put("EUR", 0.92);
        rates.put("GBP", 0.79);
        rates.put("JPY", 156.10);

        System.out.println("Available Currencies: USD INR EUR GBP JPY");

        System.out.print("Base Currency: ");
        String from = sc.next().toUpperCase();

        System.out.print("Target Currency: ");
        String to = sc.next().toUpperCase();

        System.out.print("Amount: ");
        double amount = sc.nextDouble();

        if (!rates.containsKey(from) || !rates.containsKey(to)) {
            System.out.println("Invalid currency.");
            return;
        }

        double usdAmount = amount / rates.get(from);
        double converted = usdAmount * rates.get(to);

        System.out.printf("Converted Amount: %.2f %s%n", converted, to);
    }
}