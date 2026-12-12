public class Exercise33 {
    public static void main(String[] args) {
        int[] numbers = {25, 60, 85, 12, 51, 50};
        int count = 0;
        for (int n : numbers) {
            if (n > 50) {
                count++;
            }
        }
        System.out.println("Values greater than 50: " + count);
    }
}
