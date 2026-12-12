public class Exercise34 {
    public static void main(String[] args) {
        double[] marks = {75.0, 45.0, 50.0, 88.5, 39.0};
        double total = 0.0;
        for (double mark : marks) {
            total += mark;
            String status = (mark >= 50) ? "Pass" : "Fail";
            System.out.println("Mark " + mark + ": " + status);
        }
        double average = total / marks.length;
        System.out.println("Average: " + average);
    }
}
