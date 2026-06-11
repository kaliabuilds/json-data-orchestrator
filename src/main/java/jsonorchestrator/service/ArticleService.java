package jsonorchestrator.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jsonorchestrator.Main;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

public class ArticleService {

    public String[] getAuthorTitles(String author) {
        System.out.println("Fetching articles for author: " + author);
        String[] allTitles = new String[0];

        String urlString = "https://jsonmock.hackerrank.com/api/articles?author=" + author;

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().uri(URI.create(urlString)).GET().build();
            HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
            String jsonResponse = response.body();

            ObjectMapper mapper = Main.MAPPER;
            JsonNode rootNode = mapper.readTree(jsonResponse);
            JsonNode dataArray = rootNode.get("data");

            if (dataArray != null && dataArray.isArray()) {
                allTitles = new String[dataArray.size()];

                for (int i = 0; i < dataArray.size(); i++) {
                    JsonNode individualArticle = dataArray.get(i);
                    JsonNode titleNode = individualArticle.get("title");

                    String title;
                    if (titleNode != null && !titleNode.isNull() && titleNode.isTextual()) {
                        title = titleNode.asText();
                    } else {
                        title = "no title";
                    }

                    allTitles[i] = title;
                }
            }
        } catch (IOException e) {
            System.err.println("Network/Parsing error occurred while fetching data: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("The request operations were interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }

        return allTitles;
    }
}