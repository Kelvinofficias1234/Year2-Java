import java.util.Scanner;

public class Exercise23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter password: ");
        String password = sc.next();
        while (!password.equals("Java123")) {
            System.out.print("Incorrect. Enter password again: ");
            password = sc.next();
        }
        System.out.println("Access granted!");
        sc.close();
    }
}
