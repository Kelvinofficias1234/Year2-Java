import java.util.Scanner;

public class Exercise28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0.0;
        double price;
        do {
            System.out.print("Enter item price (-1 to stop): ");
            price = sc.nextDouble();
            if (price != -1) {
                total += price;
            }
        } while (price != -1);
        System.out.println("Total price: " + total);
        sc.close();
    }
}
