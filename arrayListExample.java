import java.util.ArrayList;
public class arrayListExample{
    public static void main(String[] args){
        ArrayList<String> fruits = new ArrayList<String>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        System.out.println(fruits);
        fruits.remove(1);
        System.out.println(fruits);
        fruits.set(1, "Avacado");
        System.out.println(fruits);
    }
}