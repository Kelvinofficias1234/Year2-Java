import java.util.Scanner;

public class Exercise15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double total = 0.0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter mark " + i + ": ");
            total += sc.nextDouble();
        }
        double average = total / 5.0;
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        sc.close();
    }
}
