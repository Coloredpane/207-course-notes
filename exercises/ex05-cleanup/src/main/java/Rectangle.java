/**
 * A rectangle with a width and a height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Create a rectangle with given dimensions.
     *
     * @param width width of the rectangle
     * @param height height of the rectangle
     */
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Return the area of this rectangle.
     *
     * @return width multiplied by height
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales both dimensions of this rectangle.
     *
     * @param factor the number to multiply each dimension by
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Check if this rectangle has a larger area than another.
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle's area is larger
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}