class Rectangle {
    public double length;
    public double width;

    public double calculateArea() {
        return length * width;
    }
}

public class Exercise42 {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.length = 6.0;
        rect.width = 4.0;
        System.out.println("Area: " + rect.calculateArea());
    }
}
