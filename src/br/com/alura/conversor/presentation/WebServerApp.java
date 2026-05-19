package br.com.alura.conversor.presentation;

import br.com.alura.conversor.application.ConvertCurrencyUseCase;
import br.com.alura.conversor.domain.model.CurrencyConversion;
import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class WebServerApp {
    private final ConvertCurrencyUseCase useCase;
    private final Gson gson;

    public WebServerApp(ConvertCurrencyUseCase useCase) {
        this.useCase = useCase;
        this.gson = new Gson();
    }

    public void start() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

            // API Endpoint (Comunica o Frontend com o Java)
            server.createContext("/api/convert", new HttpHandler() {
                @Override
                public void handle(HttpExchange exchange) throws IOException {
                    exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
                    
                    if ("GET".equals(exchange.getRequestMethod())) {
                        handleConvert(exchange);
                    } else {
                        exchange.sendResponseHeaders(405, -1);
                    }
                }
            });

            // Endpoint para servir o Front-end estático (HTML, CSS, JS)
            server.createContext("/", new HttpHandler() {
                @Override
                public void handle(HttpExchange exchange) throws IOException {
                    String path = exchange.getRequestURI().getPath();
                    if (path.equals("/")) {
                        path = "/index.html";
                    }
                    
                    Path filePath = Paths.get("frontend" + path);
                    if (Files.exists(filePath) && !Files.isDirectory(filePath)) {
                        byte[] bytes = Files.readAllBytes(filePath);
                        if (path.endsWith(".html")) {
                            exchange.getResponseHeaders().add("Content-Type", "text/html; charset=UTF-8");
                        } else if (path.endsWith(".css")) {
                            exchange.getResponseHeaders().add("Content-Type", "text/css; charset=UTF-8");
                        } else if (path.endsWith(".js")) {
                            exchange.getResponseHeaders().add("Content-Type", "application/javascript; charset=UTF-8");
                        }
                        exchange.sendResponseHeaders(200, bytes.length);
                        OutputStream os = exchange.getResponseBody();
                        os.write(bytes);
                        os.close();
                    } else {
                        String response = "404 (Not Found)\n";
                        exchange.sendResponseHeaders(404, response.length());
                        OutputStream os = exchange.getResponseBody();
                        os.write(response.getBytes());
                        os.close();
                    }
                }
            });

            server.setExecutor(null);
            server.start();
            System.out.println(">>> Web Interface started! Open http://localhost:8080 in your browser. <<<");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleConvert(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        Map<String, String> params = parseQuery(query);

        try {
            String base = params.get("base");
            String target = params.get("target");
            double amount = Double.parseDouble(params.get("amount"));

            CurrencyConversion result = useCase.execute(base, target, amount);
            String jsonResponse = gson.toJson(result);

            exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");
            exchange.sendResponseHeaders(200, jsonResponse.getBytes("UTF-8").length);
            OutputStream os = exchange.getResponseBody();
            os.write(jsonResponse.getBytes("UTF-8"));
            os.close();
        } catch (Exception e) {
            String errorResponse = gson.toJson(Map.of("error", e.getMessage()));
            exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");
            exchange.sendResponseHeaders(400, errorResponse.getBytes("UTF-8").length);
            OutputStream os = exchange.getResponseBody();
            os.write(errorResponse.getBytes("UTF-8"));
            os.close();
        }
    }

    private Map<String, String> parseQuery(String query) {
        Map<String, String> result = new HashMap<>();
        if (query == null) return result;
        for (String param : query.split("&")) {
            String[] entry = param.split("=");
            if (entry.length > 1) {
                result.put(entry[0], entry[1]);
            } else {
                result.put(entry[0], "");
            }
        }
        return result;
    }
}
