package br.com.alura.conversor.application;

import br.com.alura.conversor.domain.model.CurrencyConversion;
import br.com.alura.conversor.domain.repository.ExchangeRateRepository;

public class ConvertCurrencyUseCase {
    private final ExchangeRateRepository repository;

    public ConvertCurrencyUseCase(ExchangeRateRepository repository) {
        this.repository = repository;
    }

    public CurrencyConversion execute(String baseCurrency, String targetCurrency, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (baseCurrency == null || baseCurrency.isBlank() || targetCurrency == null || targetCurrency.isBlank()) {
            throw new IllegalArgumentException("Currencies cannot be empty.");
        }
        return repository.getConversion(baseCurrency.toUpperCase(), targetCurrency.toUpperCase(), amount);
    }
}
