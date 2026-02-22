public class largest {
    public static void main(String[] args){
        int[] values = { 10, 20, 30, 40, 50};
        int largest = values[0];
        for(int i = 0; i < values.length; i++){
            if(values[i] > largest){
                largest = values[i];
            }
        }

        System.out.println("Largest is:" + largest);

    }
}