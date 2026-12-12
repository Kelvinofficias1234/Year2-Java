public class Exercise32 {
    public static void main(String[] args) {
        int[] numbers = {14, 52, 8, 91, 33};
        int largest = numbers[0];
        for (int n : numbers) {
            if (n > largest) {
                largest = n;
            }
        }
        System.out.println("Largest value: " + largest);
    }
}
