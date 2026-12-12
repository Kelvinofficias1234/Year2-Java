class Product {
    public String name;
    public double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class Exercise45 {
    public static void main(String[] args) {
        Product[] products = {
            new Product("Keyboard", 25.0),
            new Product("Mouse", 15.0),
            new Product("Monitor", 180.0)
        };

        for (Product p : products) {
            System.out.println(p.name + " - $" + p.price);
        }
    }
}
