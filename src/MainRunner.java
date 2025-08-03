import java.util.List;

import figure.Circle;
import figure.Ring;

/**
 * @author m.erdyakov
 */
public class MainRunner {
    private final static IntegralApproximator approx = new IntegralApproximator();

    public static void main(String[] args) {
        double circleRadius = 3;

        Circle circle = new Circle(circleRadius);
        double canonicalArea = circle.area();

        final double EPSILON = 1e-9;
        for (double dx = circleRadius; dx > EPSILON; dx = dx / 2) {
            List<Ring> rings = circle.slice(dx);

            double approxArea = approx.calculateTotalArea(rings.stream().map(Ring::cut).toList());

            System.out.printf("Canonical area: %.9f | Approx area: %.9f by dx: %.9f\n", canonicalArea, approxArea, dx);
        }
    }
}
