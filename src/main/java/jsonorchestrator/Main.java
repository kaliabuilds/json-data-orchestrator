package jsonorchestrator;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import jsonorchestrator.service.ArticleService;
import jsonorchestrator.service.DroneRouterService;

import java.util.Arrays;

public class Main {

    // Centralized, pre-configured instance right at the entry point
    public static final ObjectMapper MAPPER = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            .enable(SerializationFeature.INDENT_OUTPUT);

    public static void main(String[] args) {
        // ArticleService Section --- Read json file from API and return author titles
        ArticleService articleService = new ArticleService();
        String author = "epaga";
        String[] authorTitles = articleService.getAuthorTitles(author);

        // Print out all titles to check they were all grabbed
        System.out.println(Arrays.toString(authorTitles));

        // DroneRouterService Section --- Read json file from input json file and return output json
        DroneRouterService routerService = new DroneRouterService();

        // References local files sitting at the root workspace of your project
        routerService.executeRouting("order-data-input.json", "routes-output.json");
    }
}