import java.util.Arrays;
public class arraysToString{
    private static double[] cube(double[] a) {
        for (int i = 0; i < a.length; i++) {
            a[i] = Math.pow(a[i], 3);
        }
        return a;
    }

    public static void main(String[] args) {
        double [] arr = {1.0, 2.0, 3.0, 4.0, 5.0};
        System.out.println("Original array: " + Arrays.toString(arr));
        double[] cubedArr = cube(arr);
        System.out.println("Cubed Array: " + Arrays.toString(cubedArr));
    }
};