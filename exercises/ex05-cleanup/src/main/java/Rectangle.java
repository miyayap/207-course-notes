/**
 * Represents a 2-D rectangle with a width and a height.
 */
public class Rectangle {

    private double width;
    private double height;

    /**
     * Creates a rectangle with the given dimensions.
     *
     * @param width the rectangle's width
     * @param height the rectangle's height
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return width multiplied by height
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales both dimensions of this rectangle by the given factor.
     *
     * @param factor the multiplier to apply to width and height
     */
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }

    /**
     * Reports whether this rectangle has a strictly larger area than {@code other}.
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle's area is greater than {@code other}'s area
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}