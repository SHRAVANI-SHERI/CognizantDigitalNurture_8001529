import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;

public class HttpClientDemo {
    public static void main(String[] args) {

        try {
            // Create HttpClient
            HttpClient client = HttpClient.newHttpClient();

            // Create request (GitHub API example)
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.github.com"))
                    .build();

            // Send request and get response
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            // Print status code
            System.out.println("Status Code: " + response.statusCode());

            // Print response body
            System.out.println("Response Body:\n" + response.body());

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
