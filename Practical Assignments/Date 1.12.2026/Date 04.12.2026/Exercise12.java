import java.util.Scanner;

public class Exercise12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer n: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
        } else {
            for (int i = 1; i <= n; i++) {
                System.out.println(i);
            }
        }

        sc.close();
    }
}

//Print Numbers from 1 to n