import java.util.Scanner;

public class Exercise22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        System.out.print("Enter a number (0 to stop): ");
        int num = sc.nextInt();
        while (num != 0) {
            sum += num;
            System.out.print("Enter a number (0 to stop): ");
            num = sc.nextInt();
        }
        System.out.println("Sum: " + sum);
        sc.close();
    }
}
