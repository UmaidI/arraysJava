public class sumAndAverage {
    public static void main(String[] args) {
        int[] values = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
        int sum = 0;
        for(int i = 0; i < values.length; i++){
            sum = sum + values[i];

        }
        double average = (double) sum / values.length;
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

    }
}