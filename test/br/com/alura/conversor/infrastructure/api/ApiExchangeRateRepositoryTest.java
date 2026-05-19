package br.com.alura.conversor.infrastructure.api;

import br.com.alura.conversor.domain.model.CurrencyConversion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ApiExchangeRateRepositoryTest {

    private ApiExchangeRateRepository repository;

    @BeforeEach
    void setUp() {
        // Usando a chave de API real vinda das variáveis de ambiente
        String apiKey = System.getenv("EXCHANGE_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("A variável de ambiente EXCHANGE_API_KEY deve estar configurada para rodar os testes de integração.");
        }
        repository = new ApiExchangeRateRepository(apiKey);
    }

    @Test
    void shouldFetchRealConversionFromApi() {
        // Arrange
        String base = "USD";
        String target = "BRL";
        double amount = 10.0;

        // Act
        CurrencyConversion result = repository.getConversion(base, target, amount);

        // Assert
        assertNotNull(result, "A conversão não deveria ser nula.");
        assertEquals("USD", result.baseCurrency(), "A moeda base deveria ser USD.");
        assertEquals("BRL", result.targetCurrency(), "A moeda alvo deveria ser BRL.");
        assertEquals(10.0, result.amount(), "O valor da quantia deveria ser 10.0.");
        
        // A taxa de conversão de fato muda dinamicamente pela API.
        // Em testes de integração, avaliamos o comportamento correto em vez do valor exato.
        assertTrue(result.conversionRate() > 0, "A taxa de conversão obtida deveria ser maior que zero.");
        assertTrue(result.conversionResult() > 0, "O resultado final obtido deveria ser maior que zero.");
        
        // Confirma que a lógica matemática aplicada internamente pela API (ou DTO) está coerente
        assertEquals(amount * result.conversionRate(), result.conversionResult(), 0.0001, "O resultado total não corresponde a quantia multiplicada pela taxa.");
    }

    @Test
    void shouldThrowExceptionWhenCurrencyIsInvalid() {
        // Arrange
        String invalidBase = "INVALID_CURRENCY";
        String target = "BRL";
        double amount = 10.0;

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            repository.getConversion(invalidBase, target, amount);
        });

        // Garante que o Repositório falhou de forma controlada repassando o erro apropriado
        assertTrue(exception.getMessage().contains("Failed to get conversion from API") 
                   || exception.getMessage().contains("Error fetching"),
                   "Deveria ter lançado uma exceção com uma mensagem de erro indicando a falha de comunicação/API.");
    }
}
