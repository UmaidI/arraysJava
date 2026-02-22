public class calculateAverage {
    public static double average(int[][][] tensor){
        int sum = 0;
        for (int i =0; i < tensor.length; i++){
            for (int j = 0; j < tensor[i].length; j++){
                for (int k = 0; k < tensor[i][j].length; k++){
                    sum += tensor[i][j][k];
                }
            }
        }
        return (double) sum / (tensor.length * tensor[0].length * tensor[0][0].length);
    }
    public static void main(String[] args) {
        int[][][] tensor = {
                {{1, 2, 3}, {4, 5, 6}},
                {{7, 8, 9}, {10, 11, 12}}
        };
        System.out.println("Average: " + average(tensor));
    }
}