package br.com.alura.conversor.domain.repository;

import br.com.alura.conversor.domain.model.CurrencyConversion;

public interface ExchangeRateRepository {
    CurrencyConversion getConversion(String baseCurrency, String targetCurrency, double amount);
}
