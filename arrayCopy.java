import java.util.Arrays;
public class arrayCopy {
    private static double[] cube(double[] a) {
        double[] b = Arrays.copyOf(a, a.length);

        for (int i = 0; i < a.length; i++) {
            b[i] = Math.pow(b[i], 3);
        }
        return b;
    }

    public static void main(String[] args) {
        double [] arr = {1.0, 2.0, 3.0, 4.0, 5.0};
        System.out.println("Original array: " + Arrays.toString(arr));
        double[] cubedArr = cube(arr);
        System.out.println("Cubed Array: " + Arrays.toString(cubedArr));
        System.out.println("Original array after cubing: " + Arrays.toString(arr));
    }
};