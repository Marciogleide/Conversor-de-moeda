import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;

public class ExchangeService {

    private static final String API_KEY = "SUA_CHAVE_AQUI";

    public double getRate(String baseCurrency, String targetCurrency) throws IOException, InterruptedException {

        String url = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + baseCurrency;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        Gson gson = new Gson();
        CurrencyResponse currencyResponse = gson.fromJson(response.body(), CurrencyResponse.class);

        return currencyResponse.getConversionRates().get(targetCurrency);
    }
}