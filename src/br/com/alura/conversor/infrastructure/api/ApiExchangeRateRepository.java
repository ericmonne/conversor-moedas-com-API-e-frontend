package br.com.alura.conversor.infrastructure.api;

import br.com.alura.conversor.domain.model.CurrencyConversion;
import br.com.alura.conversor.domain.repository.ExchangeRateRepository;
import br.com.alura.conversor.infrastructure.api.dto.ExchangeRateResponse;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiExchangeRateRepository implements ExchangeRateRepository {
    private final String urlBase = "https://v6.exchangerate-api.com/v6/";
    private final String apiKey;
    private final HttpClient httpClient;
    private final Gson gson;

    public ApiExchangeRateRepository(String apiKey) {
        this.apiKey = apiKey;
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    @Override
    public CurrencyConversion getConversion(String baseCurrency, String targetCurrency, double amount) {
        try {
            URI uri = URI.create(urlBase + apiKey + "/pair/" + baseCurrency + "/" + targetCurrency + "/" + amount);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException("Error fetching exchange rates. HTTP Status: " + response.statusCode());
            }

            ExchangeRateResponse apiResponse = gson.fromJson(response.body(), ExchangeRateResponse.class);

            if ("error".equalsIgnoreCase(apiResponse.result())) {
                throw new RuntimeException("API returned an error for the requested conversion.");
            }

            return apiResponse.toModel(amount);

        } catch (Exception e) {
            throw new RuntimeException("Failed to get conversion from API: " + e.getMessage(), e);
        }
    }
}
