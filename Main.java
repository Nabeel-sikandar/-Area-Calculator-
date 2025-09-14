public class Main {
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();

        // Circle area
        System.out.println("Circle area: " + calculator.area(5.0));

        // Rectangle area
        System.out.println("Rectangle area: " + calculator.area(4.0, 6.0));

        // Square area using int parameter
        System.out.println("Square area: " + calculator.area(3));

        // Square area using double parameter with shape identifier
        System.out.println("Square area: " + calculator.area(3.0, "square"));
    }
}