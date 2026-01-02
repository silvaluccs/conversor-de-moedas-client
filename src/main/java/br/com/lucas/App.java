package br.com.lucas;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;
import com.fasterxml.jackson.databind.ObjectMapper; 

public class App {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("No arguments provided. Please provide the API Key.");
            return;
        }

        String api = args[0]; // Ajustado para o índice 0
        Scanner read = new Scanner(System.in);
        boolean isValid = false;
        Currencies source = null;
        Currencies target = null;

        do {
            System.out.println("Choose the pair source and target currencies: ");
            System.out.println("1. USD -> BRL | 2. BRL -> USD | 3. EUR -> BRL");
            System.out.println("4. BRL -> EUR | 5. GBP -> BRL | 6. BRL -> GBP");
            System.out.println("7. ARS -> BRL | 8. BRL -> ARS | 9. CAD -> BRL");
            System.out.println("10. BRL -> CAD | 11. AUD -> BRL | 12. BRL -> AUD");

            
            int option = read.nextInt();
            isValid = true;
            switch (option) {
                case 1: source = Currencies.USD; target = Currencies.BRL; break;
                case 2: source = Currencies.BRL; target = Currencies.USD; break;
                case 3: source = Currencies.EUR; target = Currencies.BRL; break;
                case 4: source = Currencies.BRL; target = Currencies.EUR; break;
                case 5: source = Currencies.GBP; target = Currencies.BRL; break;
                case 6: source = Currencies.BRL; target = Currencies.GBP; break;
                case 7: source = Currencies.ARS; target = Currencies.BRL; break;
                case 8: source = Currencies.BRL; target = Currencies.ARS; break;
                case 9: source = Currencies.CAD; target = Currencies.BRL; break;
                case 10: source = Currencies.BRL; target = Currencies.CAD; break;
                case 11: source = Currencies.AUD; target = Currencies.BRL; break;
                case 12: source = Currencies.BRL; target = Currencies.AUD; break;
                default:
                    System.out.println("Invalid option.");
                    isValid = false;
            }
        } while (!isValid);

        System.out.println("Enter the amount to be converted: ");
        double amount = read.nextDouble();

        Double newAmount = new App().convert(source, target, amount, api);

        if (newAmount != null) {
            System.out.printf("Converted amount: %.2f %s\n", newAmount, target.name());
        } else {
            System.out.println("Conversion failed.");
        }
    }

    public Double convert(Currencies source, Currencies target, double amount, String api) {
        HttpClient httpClient = HttpClient.newHttpClient();
        String url = "https://v6.exchangerate-api.com/v6/" + api + "/pair/" + source.name() + "/" + target.name();

        HttpRequest request = HttpRequest.newBuilder()
                                .uri(URI.create(url))
                                .build();
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                ObjectMapper mapper = new ObjectMapper();

                ConversionResponse res = mapper.readValue(response.body(), ConversionResponse.class);
                return res.conversion_rate() * amount;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    } 
} 
