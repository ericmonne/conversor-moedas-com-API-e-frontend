package br.com.alura.conversor.infrastructure.api.dto;

import br.com.alura.conversor.domain.model.CurrencyConversion;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExchangeRateResponseTest {

    @Test
    void shouldMapToDomainModelCorrectly() {
        // Arrange
        ExchangeRateResponse response = new ExchangeRateResponse(
                "success",
                "EUR",
                "USD",
                1.1,
                22.0
        );

        // Act
        CurrencyConversion model = response.toModel(20.0);

        // Assert
        assertNotNull(model);
        assertEquals("EUR", model.baseCurrency());
        assertEquals("USD", model.targetCurrency());
        assertEquals(20.0, model.amount());
        assertEquals(1.1, model.conversionRate());
        assertEquals(22.0, model.conversionResult());
    }
}
