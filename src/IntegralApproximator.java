import java.util.List;

import figure.Rectangle;

/**
 * @author m.erdyakov
 */
public class IntegralApproximator {
    public double calculateTotalArea(List<Rectangle> rectangles) {
        double totalArea = 0;

        for (Rectangle rectangle : rectangles) {
            totalArea += rectangle.area();
        }

        return totalArea;
    }
}
