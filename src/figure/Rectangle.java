package figure;

/**
 * @author m.erdyakov
 */
public record Rectangle(double width, double height) {
    public double area() {
        return width * height;
    }
}
