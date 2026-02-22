
public class linearSearch {
public static void main(String[] args) {
    int[] values = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
    int searchedValue = 100;
    int pos = 0;
    boolean found = false;
    while (pos < values.length && !found) {
        if (values[pos] == searchedValue){
        found = true;
        } 
        else {
            pos++;
} }

if (found) { System.out.println("Found at position: " + pos); } 
    else { System.out.println("Not found"); }


}}
