package jsonorchestrator.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import jsonorchestrator.Main;
import jsonorchestrator.model.DroneModels.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DroneRouterService {

    public void executeRouting(String inputPath, String outputPath) {
        if (inputPath == null || outputPath == null) {
            System.err.println("Router execution aborted: File path arguments cannot be null.");
            return;
        }

        File inputFile = new File(inputPath);
        File outputFile = new File(outputPath);

        if (!inputFile.exists()) {
            System.err.println("Router execution aborted: Missing configuration source at " + inputPath);
            return;
        }

        try {
            ObjectMapper mapper = Main.MAPPER;
            RootInput inputData = mapper.readValue(inputFile, RootInput.class);
            RootOutput outputData = assignOrdersToDrones(inputData);

            mapper.writeValue(outputFile, outputData);
        } catch (IOException e) {
            System.err.println("JSON execution error: " + e.getMessage());
        }
    }

    private RootOutput assignOrdersToDrones(RootInput input) {
        if (input == null || input.orders() == null || input.distributionCenters() == null) {
            return new RootOutput(new ArrayList<>());
        }

        List<Order> orders = new ArrayList<>(input.orders());
        int droneCount = input.distributionCenters().numberOfDrones();

        if (orders.isEmpty() || droneCount <= 0) {
            return new RootOutput(new ArrayList<>());
        }

        // Sort orders by latitude, then longitude to cluster nearby locations together
        orders.sort(Comparator.comparingDouble(Order::latitude)
                .thenComparingDouble(Order::longitude));

        List<Route> routes = new ArrayList<>();
        for (int i = 0; i < droneCount; i++) {
            routes.add(new Route(i + 1, new ArrayList<>()));
        }

        // Distribute sorted orders to balance the workload geographically
        for (int i = 0; i < orders.size(); i++) {
            int droneIndex = i % droneCount;
            routes.get(droneIndex).orders().add(orders.get(i).orderId());
        }

        return new RootOutput(routes);
    }
}