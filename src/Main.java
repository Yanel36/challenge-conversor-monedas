import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {

    private static final String API_KEY = "TU_API_KEY";

    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 7) {
            exibirMenu();
            opcion = lectura.nextInt();

            if (opcion == 7) {
                System.out.println("Programa finalizado.");
                break;
            }

            String monedaBase = "";
            String monedaDestino = "";

            switch (opcion) {
                case 1:
                    monedaBase = "USD";
                    monedaDestino = "ARS";
                    break;
                case 2:
                    monedaBase = "ARS";
                    monedaDestino = "USD";
                    break;
                case 3:
                    monedaBase = "USD";
                    monedaDestino = "BRL";
                    break;
                case 4:
                    monedaBase = "BRL";
                    monedaDestino = "USD";
                    break;
                case 5:
                    monedaBase = "USD";
                    monedaDestino = "COP";
                    break;
                case 6:
                    monedaBase = "COP";
                    monedaDestino = "USD";
                    break;
                default:
                    System.out.println("Opción inválida.");
                    continue;
            }

            System.out.print("Ingrese el valor que deseas convertir: ");
            double cantidad = lectura.nextDouble();

            double tasa = obtenerTasaCambio(monedaBase, monedaDestino);

            if (tasa != -1) {
                double resultado = convertirMoneda(cantidad, tasa);
                System.out.println("El valor " + cantidad + " [" + monedaBase + "] corresponde al valor final de =>>> "
                        + resultado + " [" + monedaDestino + "]");
            } else {
                System.out.println("No se pudo obtener la tasa de cambio.");
            }

            System.out.println();
        }

        lectura.close();
    }

    public static void exibirMenu() {
        System.out.println("*************************************************");
        System.out.println("Sea bienvenido/a al Conversor de Moneda =]");
        System.out.println("1) Dólar =>> Peso argentino");
        System.out.println("2) Peso argentino =>> Dólar");
        System.out.println("3) Dólar =>> Real brasileño");
        System.out.println("4) Real brasileño =>> Dólar");
        System.out.println("5) Dólar =>> Peso colombiano");
        System.out.println("6) Peso colombiano =>> Dólar");
        System.out.println("7) Salir");
        System.out.println("*************************************************");
        System.out.print("Elija una opción válida: ");
    }

    public static double obtenerTasaCambio(String base, String destino) {
        String url = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/" + base + "/" + destino;

        HttpClient cliente = HttpClient.newHttpClient();
        HttpRequest solicitud = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try {
            HttpResponse<String> respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());
            String jsonRespuesta = respuesta.body();

            JsonElement elemento = JsonParser.parseString(jsonRespuesta);
            JsonObject objetoRoot = elemento.getAsJsonObject();

            return objetoRoot.get("conversion_rate").getAsDouble();
        } catch (Exception e) {
            System.out.println("Ocurrió un error al consultar la API.");
            System.out.println(e.getMessage());
            return -1;
        }
    }

    public static double convertirMoneda(double cantidad, double tasa) {
        return cantidad * tasa;
    }
}