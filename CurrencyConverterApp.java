import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Scanner;

public class CurrencyConverterApp {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.println("=================================================");
        System.out.println("   WorldConnect Global Currency Converter   ");
        System.out.println("=================================================");
        System.out.println("Fetching live exchange rates... Please wait...");

        try {
            // Step 1: Currency Selection
            System.out.println("\nAvailable Currencies: USD, EUR, GBP, INR, AUD, CAD, JPY");

            System.out.print("Enter Base Currency (e.g., USD): ");
            String baseCurrency = inputScanner.next().toUpperCase();

            System.out.print("Enter Target Currency (e.g., INR): ");
            String targetCurrency = inputScanner.next().toUpperCase();

            // Step 2: Amount Input
            System.out.print("Enter Amount to convert: ");
            double amount = inputScanner.nextDouble();

            // Step 3: Fetch Real-Time Rate (Unique Logic)
            // We use a helper function to keep the main code clean
            double exchangeRate = getExchangeRate(baseCurrency, targetCurrency);

            if (exchangeRate == -1) {
                System.out.println("❌ Error: Could not fetch rates. Please check your internet or currency codes.");
            } else {
                // Step 4: Conversion & Unique Feature (Service Fee)
                double convertedAmount = amount * exchangeRate;

                // unique touch: Simulating a 1% bank processing fee
                double serviceFee = convertedAmount * 0.01;
                double finalAmount = convertedAmount - serviceFee;

                // Step 5: Display Result
                System.out.println("\n--------------- CONVERSION RECEIPT ---------------");
                System.out.printf("Exchange Rate   : 1 %s = %.4f %s%n", baseCurrency, exchangeRate, targetCurrency);
                System.out.printf("Original Amount : %.2f %s%n", amount, baseCurrency);
                System.out.printf("Converted Value : %.2f %s%n", convertedAmount, targetCurrency);
                System.out.println("--------------------------------------------------");
                System.out.printf("Transaction Fee : -%.2f %s (1%%)%n", serviceFee, targetCurrency);
                System.out.printf("FINAL PAYOUT    : %.2f %s%n", finalAmount, targetCurrency);
                System.out.println("--------------------------------------------------");
            }

        } catch (Exception e) {
            System.out.println("Invalid input! Please restart the program.");
        }

        inputScanner.close();
    }

    /**
     * This method connects to a free public API to get real-time rates.
     * It uses standard Java libraries so you don't need to download extra jars.
     */
    private static double getExchangeRate(String base, String target) {
        try {
            // We use the free API from open.er-api.com
            String urlString = "https://open.er-api.com/v6/latest/" + base;
            URL url = new URL(urlString);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            // Read the response from the API
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Parse the JSON manually to find the target currency
            // (We do this manually to avoid needing external libraries like Gson/Jackson)
            String jsonResponse = response.toString();
            String searchKey = "\"" + target + "\":";

            int index = jsonResponse.indexOf(searchKey);
            if (index == -1) return -1; // Currency not found

            // Extract the number after the currency code
            int startIndex = index + searchKey.length();
            int endIndex = jsonResponse.indexOf(",", startIndex);
            if (endIndex == -1) endIndex = jsonResponse.indexOf("}", startIndex); // Handle end of JSON

            String rateString = jsonResponse.substring(startIndex, endIndex);
            return Double.parseDouble(rateString);

        } catch (Exception e) {
            // If offline or error, return -1 to signal failure
            return -1;
        }
    }
}