import java.util.Map;

public class Principal {
    public static void main(String[] args) {
        ConsultaMoeda consulta = new ConsultaMoeda();
        Moedas moedas = consulta.buscaMoeda("USD");

        if (moedas != null) {
            double valorParaConverter = 10.0;
            Map<String, Double> taxas = (Map<String, Double>) moedas.conversion_rates();
            
            System.out.println("--- Conversão de 10 USD ---");
            System.out.println("BRL: " + String.format("%.2f", valorParaConverter * taxas.get("BRL")));
            System.out.println("EUR: " + String.format("%.2f", valorParaConverter * taxas.get("EUR")));
            System.out.println("JPY: " + String.format("%.2f", valorParaConverter * taxas.get("JPY")));
            System.out.println("GBP: " + String.format("%.2f", valorParaConverter * taxas.get("GBP")));
            System.out.println("ARS: " + String.format("%.2f", valorParaConverter * taxas.get("ARS")));
            System.out.println("CAD: " + String.format("%.2f", valorParaConverter * taxas.get("CAD")));
        } else {
            System.out.println("Não foi possível realizar a consulta.");
        }
    }
}