import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaMoeda {
    public Moedas buscaMoeda(String moeda) {
        // Substitua pela sua chave real de acesso à API
        String endereco = "https://v6.exchangerate-api.com/v6/8cc48e260a196159fcd58177/latest/" + moeda;

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(endereco))
                    .build();

            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            return new Gson().fromJson(response.body(), Moedas.class);
        } catch (Exception e) {
            System.out.println("Erro na consulta: " + e.getMessage());
            return null;
        }
    }
}
