package figure;

/**
 * @author m.erdyakov
 */
public record Ring(double innerRadius, double width) {
    public Rectangle cut() {
        return new Rectangle(2 * Math.PI * innerRadius, width);
    }
}
