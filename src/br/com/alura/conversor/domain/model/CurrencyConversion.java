package br.com.alura.conversor.domain.model;

public record CurrencyConversion(
        String baseCurrency,
        String targetCurrency,
        double amount,
        double conversionRate,
        double conversionResult
) {
}
