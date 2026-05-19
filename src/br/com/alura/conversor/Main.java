package br.com.alura.conversor;

import br.com.alura.conversor.application.ConvertCurrencyUseCase;
import br.com.alura.conversor.domain.repository.ExchangeRateRepository;
import br.com.alura.conversor.infrastructure.api.ApiExchangeRateRepository;
import br.com.alura.conversor.presentation.ConsoleApp;
import br.com.alura.conversor.presentation.WebServerApp;

public class Main {
    public static void main(String[] args) {
        // Lê a chave de API das variáveis de ambiente para mantê-la segura
        String apiKey = System.getenv("EXCHANGE_API_KEY");
        
        if (apiKey == null || apiKey.isBlank()) {
            System.err.println("ERRO: A variável de ambiente EXCHANGE_API_KEY não foi configurada.");
            System.err.println("Configure-a no seu sistema ou na sua IDE antes de executar a aplicação.");
            System.exit(1);
        }
        
        ExchangeRateRepository repository = new ApiExchangeRateRepository(apiKey);

        // 2. Setup Application Use Cases
        ConvertCurrencyUseCase useCase = new ConvertCurrencyUseCase(repository);

        // 3. Setup UI (Web Server)
        WebServerApp webApp = new WebServerApp(useCase);
        webApp.start();

        // 4. Setup UI (Console)
        ConsoleApp app = new ConsoleApp(useCase);
        app.start();
    }
}
