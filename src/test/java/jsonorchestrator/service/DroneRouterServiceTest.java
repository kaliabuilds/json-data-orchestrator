package jsonorchestrator.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import jsonorchestrator.model.DroneModels.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DroneRouterServiceTest {
    private DroneRouterService routerService = new DroneRouterService();

    @Test
    public void testExecuteRouting_WithWholePositiveNumbers(@TempDir Path tempWorkspace) throws IOException {
        ObjectMapper localMapper = new ObjectMapper();

        File tempInputFile = tempWorkspace.resolve("test_input.json").toFile();
        File tempOutputFile = tempWorkspace.resolve("test_output.json").toFile();

        DistributionCenters dc = new DistributionCenters(2);
        List<Order> orders = List.of(
                new Order("1", 30.0, 90.0),
                new Order("2", 10.0, 40.0),
                new Order("3", 20.0, 70.0)
        );
        RootInput mockInput = new RootInput(dc, orders);

        localMapper.writeValue(tempInputFile, mockInput);
        routerService.executeRouting(tempInputFile.getAbsolutePath(), tempOutputFile.getAbsolutePath());

        RootOutput generatedOutput = localMapper.readValue(tempOutputFile, RootOutput.class);
        assertNotNull(generatedOutput);

        Route drone1 = generatedOutput.routes().get(0);
        assertEquals("2", drone1.orders().get(0), "Drone 1 gets the lowest latitude order");
    }
}