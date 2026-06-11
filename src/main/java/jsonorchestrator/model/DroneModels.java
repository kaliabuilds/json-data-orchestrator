package jsonorchestrator.model;
import java.util.List;

public class DroneModels {
    private DroneModels() {}

    public record RootInput(DistributionCenters distributionCenters, List<Order> orders) {}

    public record DistributionCenters(int numberOfDrones) {}

    public record Order(String orderId, double latitude, double longitude) {}

    public record RootOutput(List<Route> routes) {}

    public record Route(int droneId, List<String> orders) {}
}
