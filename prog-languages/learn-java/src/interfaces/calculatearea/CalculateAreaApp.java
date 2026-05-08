package interfaces.calculatearea;

public class CalculateAreaApp {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        System.out.println("Area of circle is = " + circle.calculateArea());

        Rectangle rectangle = new Rectangle(10, 20);
        System.out.println("Area of rectangle is = " + rectangle.calculateArea());
    }
}
