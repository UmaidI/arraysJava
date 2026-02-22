import java.util.ArrayList;
import java.util.Scanner;
public class arrayListExample2 {
    public static void main(String[] args){
        ArrayList<Double> a1 = new ArrayList<Double>();
        double product = 1.0;

        System.out.println("Enter numbers ");
        
        Scanner input = new Scanner(System.in);
        while(input.hasNextDouble()){
            a1.add(input.nextDouble());

        }
        input.close();

        System.out.println("You entered: " + a1.toString());

        for (double num : a1) {
            product *= num;
        }
        System.out.println("Product: " + product);
        System.out.println(a1);
    }

}