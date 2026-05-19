package br.com.alura.conversor.presentation;

import br.com.alura.conversor.application.ConvertCurrencyUseCase;
import br.com.alura.conversor.domain.model.CurrencyConversion;

import java.util.Scanner;

public class ConsoleApp {
    private final ConvertCurrencyUseCase useCase;

    public ConsoleApp(ConvertCurrencyUseCase useCase) {
        this.useCase = useCase;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Currency Converter (Clean Architecture & SOLID) ===");

        while (true) {
            System.out.println("\nOptions:");
            System.out.println("1. Convert Currency");
            System.out.println("2. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            if ("2".equals(choice)) {
                System.out.println("Exiting...");
                break;
            } else if ("1".equals(choice)) {
                try {
                    System.out.print("Enter base currency (e.g. USD): ");
                    String base = scanner.nextLine().trim().toUpperCase();

                    System.out.print("Enter target currency (e.g. EUR): ");
                    String target = scanner.nextLine().trim().toUpperCase();

                    System.out.print("Enter amount: ");
                    double amount = Double.parseDouble(scanner.nextLine());

                    CurrencyConversion result = useCase.execute(base, target, amount);

                    System.out.printf("Success! %.2f %s = %.2f %s (Rate: %.4f)%n",
                            result.amount(), result.baseCurrency(),
                            result.conversionResult(), result.targetCurrency(),
                            result.conversionRate());

                } catch (NumberFormatException e) {
                    System.out.println("Error: Invalid amount entered.");
                } catch (Exception e) {
                    System.out.println("Error during conversion: " + e.getMessage());
                }
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }
}
