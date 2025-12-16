import java.util.Random;

public class SequentialPiEstimator implements PiEstimator {

    @Override
    public double estimatePi(SimulationConfig config) {
        long totalPoints = config.getTotalPoints();
        long hits = 0;
        Random random = new Random();

        for (long i = 0; i < totalPoints; i++) {
            // Generate random point (x, y) between 0.0 and 1.0
            double x = random.nextDouble();
            double y = random.nextDouble();

            // Check if point is inside the circle (x^2 + y^2 <= 1)
            if ((x * x) + (y * y) <= 1.0) {
                hits++;
            }
        }

        return 4.0 * hits / totalPoints;
    }
}