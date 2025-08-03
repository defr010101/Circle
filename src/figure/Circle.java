package figure;

import java.util.ArrayList;
import java.util.List;

/**
 * @author m.erdyakov
 */
public record Circle(double radius) {
    public List<Ring> slice(double sliceLength) {
        List<Ring> rings = new ArrayList<>();

        for (double currentRadius = 0; currentRadius < radius; currentRadius += sliceLength) {
            Ring ring = new Ring(currentRadius, sliceLength);
            rings.add(ring);
        }

        return rings;
    }

    public double circumference() {
        return 2 * Math.PI * radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }
}
