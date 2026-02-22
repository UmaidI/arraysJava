
import java.util.Arrays;
public class arrays {
    public static void main(String[] args) {
        int[] arrA = {1, 2, 3, 4, 5};
        int[] arrB = {6, 7, 8, 9, 10};
        for(int i = 0; i < arrA.length; i++){
            arrA[i] = 2 * arrA[i];
        }
        System.out.println(Arrays.toString(arrA));

        for(int number : arrB){
            System.out.println(number);

        }
    }
}