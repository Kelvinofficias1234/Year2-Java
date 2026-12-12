import java.util.Scanner;

public class Exercise26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mark;
        do {
            System.out.print("Enter a mark (0-100): ");
            mark = sc.nextInt();
        } while (mark < 0 || mark > 100);
        System.out.println("Valid mark entered: " + mark);
        sc.close();
    }
}
