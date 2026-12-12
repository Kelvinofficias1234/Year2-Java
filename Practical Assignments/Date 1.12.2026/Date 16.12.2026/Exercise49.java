class Circle {
    private double radius;

    public Circle(double radius) {
        setRadius(radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        if (radius >= 0) {
            this.radius = radius;
        }
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

public class Exercise49 {
    public static void main(String[] args) {
        Circle c1 = new Circle(5.0);
        Circle c2 = new Circle(-3.0);
        System.out.println("Circle 1 Area: " + c1.calculateArea());
        System.out.println("Circle 2 Area: " + c2.calculateArea());
    }
}
