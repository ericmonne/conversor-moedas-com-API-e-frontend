package br.com.alura.conversor.infrastructure.api.dto;

import br.com.alura.conversor.domain.model.CurrencyConversion;

public record ExchangeRateResponse(
        String result,
        String base_code,
        String target_code,
        double conversion_rate,
        double conversion_result
) {
    public CurrencyConversion toModel(double amount) {
        return new CurrencyConversion(
                base_code,
                target_code,
                amount,
                conversion_rate,
                conversion_result
        );
    }
}
