public class Smallest {
    public static void main(String[] args){
        int[] numbers = {5, 3, 8, 1, 4};
        int smallest = numbers[0];
        for(int i = 0; i < numbers.length; i++){
            System.out.println(numbers[i]);
            if(numbers[i] < smallest){    
                smallest = numbers[i];
            }
        }
        System.out.println("Smallest is: " + smallest);
    }
}