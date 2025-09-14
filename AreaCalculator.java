public class AreaCalculator {

    // Circle area - single double parameter
    public double area(double radius) {
        return Math.PI * radius * radius;
    }

    // Rectangle area - two double parameters
    public double area(double length, double width) {
        return length * width;
    }

    // Square area - overload with int parameter
    public double area(int side) {
        return side * side;
    }

    // Optional: Square area with double parameter using different approach
    public double area(double side, String shape) {
        if ("square".equalsIgnoreCase(shape)) {
            return side * side;
        }
        return 0;
    }
}