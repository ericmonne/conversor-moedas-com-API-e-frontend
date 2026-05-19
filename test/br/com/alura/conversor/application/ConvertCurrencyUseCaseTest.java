package br.com.alura.conversor.application;

import br.com.alura.conversor.domain.model.CurrencyConversion;
import br.com.alura.conversor.domain.repository.ExchangeRateRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ConvertCurrencyUseCaseTest {

    private ConvertCurrencyUseCase useCase;

    @BeforeEach
    void setUp() {
        // Criando um repositório fake (Mock manual) para testar o UseCase isoladamente
        ExchangeRateRepository fakeRepository = new ExchangeRateRepository() {
            @Override
            public CurrencyConversion getConversion(String baseCurrency, String targetCurrency, double amount) {
                double rate = 5.0; // Simulando taxa fixa de 5.0 para testes
                return new CurrencyConversion(baseCurrency, targetCurrency, amount, rate, amount * rate);
            }
        };
        useCase = new ConvertCurrencyUseCase(fakeRepository);
    }

    @Test
    void shouldConvertCurrencySuccessfullyWhenInputsAreValid() {
        // Act
        CurrencyConversion result = useCase.execute("USD", "BRL", 10.0);

        // Assert
        assertNotNull(result);
        assertEquals("USD", result.baseCurrency());
        assertEquals("BRL", result.targetCurrency());
        assertEquals(10.0, result.amount());
        assertEquals(5.0, result.conversionRate());
        assertEquals(50.0, result.conversionResult());
    }

    @Test
    void shouldThrowExceptionWhenAmountIsZeroOrNegative() {
        // Assert & Act
        Exception exceptionZero = assertThrows(IllegalArgumentException.class, () -> {
            useCase.execute("USD", "BRL", 0.0);
        });
        assertEquals("Amount must be greater than zero.", exceptionZero.getMessage());

        Exception exceptionNegative = assertThrows(IllegalArgumentException.class, () -> {
            useCase.execute("USD", "BRL", -5.0);
        });
        assertEquals("Amount must be greater than zero.", exceptionNegative.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenCurrencyIsInvalidOrEmpty() {
        // Assert & Act
        Exception exceptionNullBase = assertThrows(IllegalArgumentException.class, () -> {
            useCase.execute(null, "BRL", 10.0);
        });
        assertEquals("Currencies cannot be empty.", exceptionNullBase.getMessage());

        Exception exceptionEmptyTarget = assertThrows(IllegalArgumentException.class, () -> {
            useCase.execute("USD", "   ", 10.0);
        });
        assertEquals("Currencies cannot be empty.", exceptionEmptyTarget.getMessage());
    }
}
