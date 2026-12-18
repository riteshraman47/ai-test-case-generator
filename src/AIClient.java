import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class AIClient {
    public String send(String prompt) throws Exception {
        String safe = prompt
    .replace("\\", "\\\\")
    .replace("\"", "\\\"")
    .replace("\n", "\\n");
        String json = "{\"model\":\"llama3.2\",\"prompt\":\"" + safe + "\",\"stream\":false}";

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("http://localhost:11434/api/generate"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}